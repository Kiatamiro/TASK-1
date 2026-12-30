package org.example.exception;

public enum ErrorMessage {
  EMPTY_FILE("File does not contain any information"),
  NULL_ARRAY("Array cannot be null"),
  INVALID_FILE_PATH("File path cant be null or empty"),
  FILE_NOT_FOUND("File wasnt  found at the specified path"),
  INVALID_LINE_FORMAT("Line cannot be parsed into an integer array"),
  FILE_READ_ERROR("Error occurred while reading the file");


  private final String message;

  ErrorMessage(String message) {
    this.message = message;
  }

  public String getMessage() {
    return message;
  }
}
