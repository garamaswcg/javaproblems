package com.cg.local.test.stream.intermediate;

import java.util.stream.Stream;

public class ConcatExample {

    public static void main(String args[])  {
        Stream<Integer> stream1 = Stream.of(1, 2, 3);
        Stream<Integer> stream2 = Stream.of(4, 5, 6);

        // Concatenate the two streams
        Stream<Integer> mergedStream = Stream.concat(stream1, stream2);

        // Print the elements of the merged stream
        mergedStream.forEach(System.out::println);
    }
}
