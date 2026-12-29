package org.example.exception;

public enum ErrorMessage {
  EMPTY_FILE("File doesnt contain any information"),
  NULL_ARRAY("Array cant be null");

  private final String message;

  ErrorMessage(String message) {
    this.message = message;
  }

  public String getMessage() {
    return message;
  }
}
