package com.cg.local.test.stream.intermediate;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMapExample {
    public static void main(String[] args) {
        // A list of lists (nested structure)
        List<List<Integer>> nestedList = Arrays.asList(
                Arrays.asList(1, 2),
                Arrays.asList(3, 4, 5),
                Arrays.asList(6, 7)
        );

        System.out.println("Original nested list: " + nestedList);

        // Using flatMap to flatten the nested lists into a single list
        List<Integer> flattenedList = nestedList.stream()
                .flatMap(List::stream) // For each inner list, get its stream and flatten
                .collect(Collectors.toList());

        System.out.println("Flattened list: " + flattenedList);
    }
}

