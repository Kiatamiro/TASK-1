package org.example.parser;

import org.example.exception.ArrayException;

public interface ArrayStringParser {

  int[] parse(String line) throws ArrayException;
}
