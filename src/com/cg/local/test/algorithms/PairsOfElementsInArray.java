package com.cg.local.test.algorithms;

import java.util.Arrays;
import java.util.HashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class PairsOfElementsInArray {

    public static void main(String args[]) {
        int[] newarr = {1, 4, 2, 10, 23, 3, 1, 0, 20, 3, 2, 3, 20};
        Arrays.stream(newarr)
                .mapToObj(a->Integer.valueOf(a))
                .collect(Collectors.groupingBy(Function.identity(),
                        HashMap::new,Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() >1)
                .forEach(System.out::println);

    }

}
