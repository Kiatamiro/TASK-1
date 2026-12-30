package org.example.factory.impl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.entity.NumberArray;
import org.example.exception.ArrayException;
import org.example.exception.ErrorMessage;
import org.example.factory.ArrayFactory;
import org.example.parser.ArrayStringParser;
import org.example.parser.impl.ArrayStringParserImpl;

public class ArrayFactoryImpl implements ArrayFactory {

  private static final Logger LOGGER = LogManager.getLogger(ArrayFactoryImpl.class);

  private final ArrayStringParser parser = new ArrayStringParserImpl();

  @Override
  public NumberArray createArray() {
    LOGGER.info("Creating an empty NumberArray");
    return new NumberArray();
  }

  @Override
  public NumberArray createArray(int... elements) throws ArrayException {
    if (elements == null) {
      LOGGER.error("Cannot create NumberArray from null elements");
      throw new ArrayException(ErrorMessage.NULL_ARRAY);
    }

    NumberArray numberArray = new NumberArray(elements);
    LOGGER.info("Created NumberArray with {} elements", elements.length);
    return numberArray;
  }

  @Override
  public NumberArray createArrayFromLine(String line) throws ArrayException {
    int[] parsedElements = parser.parse(line);
    NumberArray numberArray = new NumberArray(parsedElements);
    LOGGER.info("Created NumberArray from line with {} elements", parsedElements.length);
    return numberArray;
  }
}
