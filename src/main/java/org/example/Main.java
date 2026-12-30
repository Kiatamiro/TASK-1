package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.entity.NumberArray;
import org.example.exception.ArrayException;
import org.example.factory.ArrayFactory;
import org.example.factory.impl.ArrayFactoryImpl;
import org.example.reader.ArrayReader;
import org.example.reader.impl.ArrayReaderImpl;
import org.example.service.ArrayCalculator;
import org.example.service.ArraySort;
import org.example.service.impl.ArrayCalculatorImpl;
import org.example.service.impl.ArrayHeapSortImpl;
import org.example.service.impl.ArrayQuickSortImpl;
import org.example.validator.FileToArrayValidator;
import org.example.validator.impl.FileToArrayValidatorImpl;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;

public class Main {

  private static final Logger LOGGER = LogManager.getLogger(Main.class);
  private static final String FILE_PATH = "data/arrays.txt";

  public static void main(String[] args) {
    ArrayReader reader = new ArrayReaderImpl();
    FileToArrayValidator validator = new FileToArrayValidatorImpl();
    ArrayFactory factory = new ArrayFactoryImpl();
    ArrayCalculator calculator = new ArrayCalculatorImpl();
    ArraySort heapSort = new ArrayHeapSortImpl();
    ArraySort quickSort = new ArrayQuickSortImpl();

    try {
      List<String> lines = reader.readLines(FILE_PATH);
      for (String line : lines) {
        if (!validator.isValid(line)) {
          LOGGER.warn("Skipping invalid line: '{}'", line);
          continue;
        }

        NumberArray numberArray = factory.createArrayFromLine(line);
        OptionalInt min = calculator.findMin(numberArray);
        OptionalInt max = calculator.findMax(numberArray);
        OptionalInt sum = calculator.findSum(numberArray);
        OptionalDouble average = calculator.findAverage(numberArray);

        int[] originalData = numberArray.getArray();
        LOGGER.info("Original array: {}", Arrays.toString(originalData));
        LOGGER.info("Min: {}, Max: {}, Sum: {}, Average: {}", min, max, sum, average);

        NumberArray arrayForHeapSort = factory.createArray(originalData);
        heapSort.sort(arrayForHeapSort);
        int[] heapSortedData = arrayForHeapSort.getArray();
        LOGGER.info("After HeapSort: {}", Arrays.toString(heapSortedData));

        NumberArray arrayForQuickSort = factory.createArray(originalData);
        quickSort.sort(arrayForQuickSort);
        int[] quickSortedData = arrayForQuickSort.getArray();
        LOGGER.info("After QuickSort: {}", Arrays.toString(quickSortedData));
      }
    } catch (ArrayException e) {
      LOGGER.error("Application execution failed", e);
    }
  }
}
