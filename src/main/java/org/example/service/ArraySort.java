package org.example.service;

import org.example.entity.NumberArray;
import org.example.exception.ArrayException;

public interface ArraySort {

  void sort(NumberArray numberArray) throws ArrayException;
}
