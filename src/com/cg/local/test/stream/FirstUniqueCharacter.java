package com.cg.local.test.stream;

import java.util.Map;
import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstUniqueCharacter {

    public static Character findFirstUnique(String str) {

        return str.chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() ==1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
    }

    public static void main(String[] args) {
        //String input = "iFollowGaneshR";
        String input = "swiss";
        Character firstUnique = findFirstUnique(input);
        System.out.println(firstUnique);
    }
}
