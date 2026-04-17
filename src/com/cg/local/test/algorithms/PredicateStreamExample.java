package com.cg.local.test.algorithms;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class PredicateStreamExample {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve");

        // Define a predicate to filter names starting with 'A'
        Predicate<String> startsWithA = (name) -> name.startsWith("A");

        // Use the predicate with the Stream API filter() method
        List<String> filteredNames = names.stream()
                .filter(startsWithA)
                .collect(Collectors.toList());

        System.out.println("Original names: " + names);
        System.out.println("Names starting with 'A': " + filteredNames); // Output: [Alice]
    }
}

