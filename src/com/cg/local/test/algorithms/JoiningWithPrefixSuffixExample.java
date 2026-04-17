package com.cg.local.test.algorithms;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class JoiningWithPrefixSuffixExample {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Dev", "Ops", "Cloud");
        System.out.println(" ");
        // Delimiter: " : ", Prefix: "<< ", Suffix: " >>"
        String joinedString = list.stream()
                .collect(Collectors.joining(" : ", "<< ", " >>"));

        System.out.println(joinedString);

        List<String> list1 = Arrays.asList("Java", "8", "Streams");

        String joinedString1 = list1.stream()
                .collect(Collectors.joining());
        System.out.println(" ");
        System.out.println(joinedString1);

        List<String> list2 = Arrays.asList("Apple", "Banana", "Orange");

        String joinedString2 = list2.stream()
                .collect(Collectors.joining(", "));

        System.out.println(" ");
        System.out.println(joinedString2);
    }
}
// Output: << Dev : Ops : Cloud >>

