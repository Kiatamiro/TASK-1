package org.example.service.impl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.entity.NumberArray;
import org.example.exception.ArrayException;
import org.example.exception.ErrorMessage;
import org.example.service.ArraySort;

public class ArrayHeapSortImpl implements ArraySort {

  private static final Logger LOGGER = LogManager.getLogger(ArrayHeapSortImpl.class);

  @Override
  public void sort(NumberArray numberArray) throws ArrayException {
    int[] array = extractValidArray(numberArray);
    if (array.length < 2) {
      LOGGER.info("Array has fewer than two elements, no sorting required");
      return;
    }

    int length = array.length;
    for (int i = length / 2 - 1; i >= 0; i--) {
      heapify(array, length, i);
    }

    for (int i = length - 1; i > 0; i--) {
      swap(array, 0, i);
      heapify(array, i, 0);
    }

    numberArray.setArray(array);
    LOGGER.info("Array sorted successfully using HeapSort");
  }

  private void heapify(int[] array, int heapSize, int rootIndex) {
    int largest = rootIndex;
    int leftChild = 2 * rootIndex + 1;
    int rightChild = 2 * rootIndex + 2;

    if (leftChild < heapSize && array[leftChild] > array[largest]) {
      largest = leftChild;
    }

    if (rightChild < heapSize && array[rightChild] > array[largest]) {
      largest = rightChild;
    }

    if (largest != rootIndex) {
      swap(array, rootIndex, largest);
      heapify(array, heapSize, largest);
    }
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
