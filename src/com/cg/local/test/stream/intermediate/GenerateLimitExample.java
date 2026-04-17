package com.cg.local.test.stream.intermediate;

import java.util.stream.Stream;

public class GenerateLimitExample {

    public static void main(String args[]) {
        Stream.generate(() -> "Hello, World!")
                .limit(5)
                .forEach(System.out::println);
// Output:
// Hello, World!
// Hello, World!
// Hello, World!
// Hello, World!
// Hello, World!

    }
}
