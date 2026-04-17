package com.cg.local.test.stream;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindDuplicates {

    public static Map<Character, Long> findDuplicates(String str) {
        return str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(),
                        Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() > 1)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    public static void main(String[] args) {
        String input = "iFollowMilindMehta";
        Map<Character, Long> duplicates = findDuplicates(input);
        duplicates.keySet().forEach(System.out::println);
    }
}