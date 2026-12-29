package org.example.service.impl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.entity.NumberArray;
import org.example.exception.ArrayException;
import org.example.exception.ErrorMessage;
import org.example.service.ArraySort;

public class ArrayQuickSortImpl implements ArraySort {

  private static final Logger LOGGER = LogManager.getLogger(ArrayQuickSortImpl.class);

  @Override
  public void sort(NumberArray numberArray) throws ArrayException {
    int[] array = extractValidArray(numberArray);
    if (array.length < 2) {
      LOGGER.info("Array has fewer than two elements, no sorting required");
      return;
    }

    quickSort(array, 0, array.length - 1);
    numberArray.setArray(array);
    LOGGER.info("Array sorted successfully using QuickSort");
  }

  private void quickSort(int[] array, int low, int high) {
    if (low < high) {
      int pivotIndex = partition(array, low, high);
      quickSort(array, low, pivotIndex - 1);
      quickSort(array, pivotIndex + 1, high);
    }
  }

  private int partition(int[] array, int low, int high) {
    int pivot = array[high];
    int smallerElementIndex = low - 1;

    for (int currentIndex = low; currentIndex < high; currentIndex++) {
      if (array[currentIndex] <= pivot) {
        smallerElementIndex++;
        swap(array, smallerElementIndex, currentIndex);
      }
    }

    swap(array, smallerElementIndex + 1, high);
    return smallerElementIndex + 1;
  }

  private void swap(int[] array, int firstIndex, int secondIndex) {
    int temp = array[firstIndex];
    array[firstIndex] = array[secondIndex];
    array[secondIndex] = temp;
  }

  private int[] extractValidArray(NumberArray numberArray) throws ArrayException {
    if (numberArray == null) {
      LOGGER.error("Input NumberArray is null");
      throw new ArrayException(ErrorMessage.NULL_ARRAY);
    }
    return numberArray.getArray();
  }
}
