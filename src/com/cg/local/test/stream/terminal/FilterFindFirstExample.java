package com.cg.local.test.stream.terminal;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FilterFindFirstExample {

    public static void main(String[] args) {
        List<String> names = Arrays.asList("Thomas","Charles", "Frank", "Charlie", "Diana");

        // Find any name that starts with "C"
        Optional<String> anyNameStartingWithC = names.stream()
                .filter(name -> name.startsWith("C"))
                .findFirst();
        System.out.println("");
        anyNameStartingWithC.ifPresent(System.out::println);
    }
}
