package com.cg.local.test.stream.intermediate;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class NthNonRepeatableChar {

    public static Character findNthNonRepeatableChar(String str, long n) {
        long skipcount = n + 1;
        return str.chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(),
                        LinkedHashMap::new,Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() ==1)
                .skip(skipcount)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
    }

    public static void main(String[] args) {
        //String input = "iFollowGaneshR";
        String input = "swiss";
        Character firstUnique = findNthNonRepeatableChar(input, 0);
        System.out.println(firstUnique);
    }
}
