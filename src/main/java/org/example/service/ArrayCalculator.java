package org.example.service;

import org.example.entity.NumberArray;
import org.example.exception.ArrayException;

import java.util.OptionalDouble;
import java.util.OptionalInt;

public interface ArrayCalculator {

  OptionalInt findMax(NumberArray numberArray) throws ArrayException;

  OptionalInt findMin(NumberArray numberArray) throws ArrayException;

  OptionalDouble findAverage(NumberArray numberArray) throws ArrayException;

  OptionalInt findSum(NumberArray numberArray) throws ArrayException;
}
