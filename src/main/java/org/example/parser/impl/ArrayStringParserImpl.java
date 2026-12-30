package org.example.parser.impl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.exception.ArrayException;
import org.example.exception.ErrorMessage;
import org.example.parser.ArrayStringParser;
import org.example.validator.FileToArrayValidator;
import org.example.validator.impl.FileToArrayValidatorImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ArrayStringParserImpl implements ArrayStringParser {

  private static final Logger LOGGER = LogManager.getLogger(ArrayStringParserImpl.class);
  private static final String NUMBER_REGEX = "[+-]?\\d+";
  private static final Pattern NUMBER_PATTERN = Pattern.compile(NUMBER_REGEX);

  private final FileToArrayValidator validator = new FileToArrayValidatorImpl();

  @Override
  public int[] parse(String line) throws ArrayException {
    if (!validator.isValid(line)) {
      LOGGER.error("Invalid string format for parsing: {}", line);
      throw new ArrayException(ErrorMessage.INVALID_LINE_FORMAT);
    }

    String trimmedLine = line.trim();
    Matcher matcher = NUMBER_PATTERN.matcher(trimmedLine);
    List<Integer> numbers = new ArrayList<>();

    try {
      while (matcher.find()) {
        String token = matcher.group();
        int number = Integer.parseInt(token);
        numbers.add(number);
      }
    } catch (NumberFormatException e) {
      LOGGER.error("Number out of int range in line: {}", trimmedLine, e);
      throw new ArrayException(ErrorMessage.INVALID_LINE_FORMAT, e);
    }

    int[] result = new int[numbers.size()];
    for (int i = 0; i < numbers.size(); i++) {
      result[i] = numbers.get(i);
    }

    LOGGER.info("Successfully parsed {} numbers from line", result.length);
    return result;
  }
}
