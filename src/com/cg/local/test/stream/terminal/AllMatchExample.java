package com.cg.local.test.stream.terminal;

import java.util.Arrays;
import java.util.List;

public class AllMatchExample {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(2, 4, 6, 8, 10);
        boolean allEven = numbers.stream().allMatch(n -> n % 2 == 0);
        System.out.println("Are all numbers even? " + allEven); // Output: Are all numbers even? true

        List<Integer> numbersMixed = Arrays.asList(2, 4, 6, 9, 10);
        boolean allEvenMixed = numbersMixed.stream().allMatch(n -> n % 2 == 0);
        System.out.println("Are all numbers mixed even? " + allEvenMixed); // Output: Are all numbers mixed even? false
    }
}

