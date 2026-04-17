package com.cg.local.test.stream.terminal;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamCountDemo {
    public static void main(String[] args) {
        System.out.println("");
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7);

        long count = numbers.stream().count();

        System.out.println("Count of elements: " + count);
    }
}
// Output: Count of elements: 7

