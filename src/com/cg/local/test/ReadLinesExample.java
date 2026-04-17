package com.cg.local.test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class ReadLinesExample {
    public static void main(String[] args) {
        Path path = Paths.get("C:\\Users\\garamasw\\OneDrive - Capgemini\\Documents\\ccm.json");
        try {
            List<String> lines = Files.readAllLines(path);
            lines.forEach(System.out::println);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

