package com.cg.local.test.stream.terminal;

import java.util.Arrays;
import java.util.List;

public class AnyMatchExample {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("apple", "banana", "cherry", "date");

        // Check if any fruit starts with 'b'
        boolean result = fruits.stream().anyMatch(fruit -> fruit.startsWith("b"));

        // Print the result
        if (result) {
            System.out.println("At least one fruit starts with 'b'.");
        } else {
            System.out.println("No fruit starts with 'b'.");
        }
    }
}
