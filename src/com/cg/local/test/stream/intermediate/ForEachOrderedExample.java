package com.cg.local.test.stream.intermediate;

import java.util.Arrays;
import java.util.List;

public class ForEachOrderedExample {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 19, 20, 1, 2);
        System.out.println("");
        // Using forEachOrdered with a sequential stream
        System.out.println("Sequential Stream forEachOrdered:");
        list.stream().filter(num->num%2==0).forEachOrdered(System.out::println);

        // Using forEachOrdered with a parallel stream guarantees encounter order
        System.out.println("\nParallel Stream forEachOrdered:");
        list.parallelStream().filter(num->num%2==0).forEachOrdered(System.out::println);
    }
}

