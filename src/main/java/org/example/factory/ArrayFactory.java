package org.example.factory;

import org.example.entity.NumberArray;
import org.example.exception.ArrayException;

public interface ArrayFactory {

  NumberArray createArray();

  NumberArray createArray(int... elements) throws ArrayException;

  NumberArray createArrayFromLine(String line) throws ArrayException;
}
