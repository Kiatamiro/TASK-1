package org.example.service.impl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.entity.NumberArray;
import org.example.exception.ArrayException;
import org.example.exception.ErrorMessage;
import org.example.service.ArrayCalculator;

import java.util.OptionalDouble;
import java.util.OptionalInt;

public class ArrayCalculatorImpl implements ArrayCalculator {

  private static final Logger LOGGER = LogManager.getLogger(ArrayCalculatorImpl.class);

  @Override
  public OptionalInt findMax(NumberArray numberArray) throws ArrayException {
    int[] array = extractValidArray(numberArray);
    if (array.length == 0) {
      LOGGER.warn("Cannot find maximum in an empty array");
      return OptionalInt.empty();
    }

    int max = array[0];
    for (int i = 1; i < array.length; i++) {
      if (array[i] > max) {
        max = array[i];
      }
    }

    LOGGER.info("Maximum value found: {}", max);
    return OptionalInt.of(max);
  }

  @Override
  public OptionalInt findMin(NumberArray numberArray) throws ArrayException {
    int[] array = extractValidArray(numberArray);
    if (array.length == 0) {
      LOGGER.warn("Cannot find minimum in an empty array");
      return OptionalInt.empty();
    }

    int min = array[0];
    for (int i = 1; i < array.length; i++) {
      if (array[i] < min) {
        min = array[i];
      }
    }

    LOGGER.info("Minimum value found: {}", min);
    return OptionalInt.of(min);
  }

  @Override
  public OptionalInt findSum(NumberArray numberArray) throws ArrayException {
    int[] array = extractValidArray(numberArray);
    if (array.length == 0) {
      LOGGER.warn("Cannot calculate sum of an empty array");
      return OptionalInt.empty();
    }

    int sum = 0;
    for (int value : array) {
      sum += value;
    }

    LOGGER.info("Sum calculated: {}", sum);
    return OptionalInt.of(sum);
  }

  @Override
  public OptionalDouble findAverage(NumberArray numberArray) throws ArrayException {
    int[] array = extractValidArray(numberArray);
    if (array.length == 0) {
      LOGGER.warn("Cannot calculate average of an empty array");
      return OptionalDouble.empty();
    }

    long sum = 0;
    for (int value : array) {
      sum += value;
    }

    double average = (double) sum / array.length;
    LOGGER.info("Average value calculated: {}", average);
    return OptionalDouble.of(average);
  }

  private int[] extractValidArray(NumberArray numberArray) throws ArrayException {
    if (numberArray == null) {
      LOGGER.error("Input NumberArray is null");
      throw new ArrayException(ErrorMessage.NULL_ARRAY);
    }
    return numberArray.getArray();
  }
}
