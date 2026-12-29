package org.example.entity;


import org.example.exception.ArrayException;
import org.example.exception.ErrorMessage;

public class NumberArray {

  private int[] array;

  public NumberArray() {
    this.array = new int[0];
  }

  public NumberArray(int... array) throws ArrayException {
    if (array == null) {
      throw new ArrayException(ErrorMessage.NULL_ARRAY);
    }
    this.array = array.clone();
  }

  public int[] getArray() {
    return array.clone();
  }


  public void setArray(int[] array) throws ArrayException {
    if (array == null) {
      throw new ArrayException(ErrorMessage.NULL_ARRAY);
    }
    this.array = array.clone();
  }
}


