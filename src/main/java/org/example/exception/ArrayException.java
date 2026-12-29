package org.example.exception;

public class ArrayException extends Exception {

  public ArrayException() {
    super();
  }

  public ArrayException(String message) {
    super(message);
  }

  public ArrayException(String message, Throwable cause) {
    super(message, cause);
  }

  public ArrayException(Throwable cause) {
    super(cause);
  }

  public ArrayException(ErrorMessage errorMessage) {
    super(errorMessage.getMessage());
  }

  public ArrayException(ErrorMessage errorMessage, Throwable cause) {
    super(errorMessage.getMessage(), cause);
  }
}


