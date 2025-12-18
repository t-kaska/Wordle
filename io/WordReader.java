package io;

import java.io.*;
import java.nio.file.*;
import java.util.*;

// read from file
public class WordReader {
    public List<String> read() {
        List<String> words = new ArrayList<>();
        try {
            for (String line : Files.readAllLines(Paths.get("wordle-words.txt"))) {
                if (line.trim().length() == 5) {
                    words.add(line.trim());
                }
            }
        } catch (IOException ignored) {}
        return words;
    }
}
