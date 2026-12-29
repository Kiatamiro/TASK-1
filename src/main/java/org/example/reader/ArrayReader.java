package org.example.reader;

import org.example.exception.ArrayException;

import java.util.List;

public interface ArrayReader {

  List<String> readLines(String filePath) throws ArrayException;
}
