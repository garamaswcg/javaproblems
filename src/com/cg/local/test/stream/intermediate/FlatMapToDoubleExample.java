package com.cg.local.test.stream.intermediate;

import java.util.Arrays;
import java.util.List;
import java.util.stream.DoubleStream;

public class FlatMapToDoubleExample {

    public static void main(String[] args) {
        System.out.println("");
        List<List<String>> nestedNumbers = Arrays.asList(
                Arrays.asList("1.5", "2.7"),
                Arrays.asList("3.1", "4.8"),
                Arrays.asList("5.0", "6.2")
        );

        // Use flatMapToDouble to convert the Stream<List<String>> to a DoubleStream
        DoubleStream doubleStream = nestedNumbers.stream().flatMapToDouble(
                list -> list.stream().mapToDouble(Double::parseDouble)
        );

        System.out.println("Flattened Double Stream elements:");
        doubleStream.forEach(System.out::println);

        // You can also perform a terminal operation, such as calculating the sum
        // double sum = nestedNumbers.stream()
        //     .flatMapToDouble(list -> list.stream().mapToDouble(Double::parseDouble))
        //     .sum();
        // System.out.println("Sum of all numbers: " + sum);
    }
}

