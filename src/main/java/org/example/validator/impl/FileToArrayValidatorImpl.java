package org.example.validator.impl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.validator.FileToArrayValidator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FileToArrayValidatorImpl implements FileToArrayValidator {

  private static final Logger LOGGER = LogManager.getLogger(FileToArrayValidatorImpl.class);
  private static final String ARRAY_LINE_REGEX = "^[+-]?\\d+(?:(?:\\s*[,;\\-]\\s*|\\s+)[+-]?\\d+)*$";
  private static final Pattern ARRAY_LINE_PATTERN = Pattern.compile(ARRAY_LINE_REGEX);

  @Override
  public boolean isValid(String line) {
    if (line == null || line.isBlank()) {
      LOGGER.debug("Line is null or blank");
      return false;
    }

    String trimmedLine = line.trim();
    Matcher matcher = ARRAY_LINE_PATTERN.matcher(trimmedLine);
    boolean valid = matcher.matches();
    LOGGER.debug("Validation result for line '{}': {}", trimmedLine, valid);
    return valid;
  }
}
