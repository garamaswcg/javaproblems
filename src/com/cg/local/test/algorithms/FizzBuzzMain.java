package com.cg.local.test.algorithms;

import java.util.stream.IntStream;

public class FizzBuzzMain {

    private static final String FIZZ_VALUE = "Fizz";
    private static final String BUZZ_VALUE = "Buzz";
    private static final int FIZZ_CONSTANT = 3;
    private static final int BUZZ_CONSTANT = 5;

    public static void main(String args[]) {
        String argVal = args[0];
        int num = Integer.parseInt(argVal);
        IntStream.rangeClosed(1,num)
                .mapToObj(a->convertNumber(a))
                .forEach(System.out::println);
    }

    private static String getFizzOrBuzz(String fizzBuzz, String existingValue,
                                        int no, int divider) {
        String returnValue = no % divider == 0 ?
                existingValue + fizzBuzz : existingValue;
        return returnValue;
    }

    private static String convertNumber(int no) {
        String fizzValue = getFizzOrBuzz(FIZZ_VALUE, "",
                no, FIZZ_CONSTANT);
        String fizzPlusBuzzValue = getFizzOrBuzz(BUZZ_VALUE, fizzValue,
                no, BUZZ_CONSTANT);
        String printFizzOrBuzzOrNo = fizzPlusBuzzValue.isEmpty() ?
                String.valueOf(no) : fizzPlusBuzzValue;
        return printFizzOrBuzzOrNo;
    }
}
