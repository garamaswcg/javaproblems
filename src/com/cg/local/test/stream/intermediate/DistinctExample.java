package com.cg.local.test.stream.intermediate;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DistinctExample {
    public static void main(String[] args) {
        System.out.println("");
        List<Integer> numbers = Arrays.asList(1, 2, 2, 3, 4, 4, 4, 5,7,5,9,7);
        System.out.println("Original list: " + numbers);
        System.out.println("");
        // Get a list of distinct elements
        List<Integer> distinctNumbers = numbers.stream()
                .distinct()
                .collect(Collectors.toList());

        System.out.println("Distinct elements: " + distinctNumbers); // Output: [1, 2, 3, 4, 5]
    }
}
