package org.example.reader.impl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.exception.ArrayException;
import org.example.exception.ErrorMessage;
import org.example.reader.ArrayReader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Stream;

public class ArrayReaderImpl implements ArrayReader {

  private static final Logger LOGGER = LogManager.getLogger(ArrayReaderImpl.class);

  @Override
  public List<String> readLines(String filePath) throws ArrayException {
    if (filePath == null || filePath.isBlank()) {
      LOGGER.error("Provided file path is null or blank");
      throw new ArrayException(ErrorMessage.INVALID_FILE_PATH);
    }

    Path path = Paths.get(filePath);
    if (!Files.exists(path) || Files.isDirectory(path)) {
      LOGGER.error("File does not exist at path: {}", filePath);
      throw new ArrayException(ErrorMessage.FILE_NOT_FOUND);
    }

    try (Stream<String> lineStream = Files.lines(path, StandardCharsets.UTF_8)) {
      List<String> lines = lineStream.toList();
      if (lines.isEmpty()) {
        LOGGER.error("File is completely empty: {}", filePath);
        throw new ArrayException(ErrorMessage.EMPTY_FILE);
      }
      LOGGER.info("Successfully read {} lines from file: {}", lines.size(), filePath);
      return lines;
    } catch (IOException e) {
      LOGGER.error("Failed to read file: {}", filePath, e);
      throw new ArrayException(ErrorMessage.FILE_READ_ERROR, e);
    }
  }
}


