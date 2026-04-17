package com.cg.local.test.stream;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class NthLargest {

    public static void main(String args[]) {
        Integer[] newarr = {1, 4, 2, 10, 23, 3, 1, 0, 20};
        Integer[] arr = {5, 2, 3 -1, 0};
        printNthLargest(newarr,5);
        printNthLargest(arr,3);
    }

    private static void printNthLargest(Integer [] array, long n) {
        System.out.println(Arrays.stream(array)
                .skip(n)
                .max(Comparator.naturalOrder())
                .get().intValue());
    }
}
