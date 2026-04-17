package com.cg.local.test.algorithms;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.IntStream;

public class PowerOfTwo {

    private static Set<Integer> twoPowerIntSet = new HashSet<>();

    public static void main(String args[]) {
        int numToVerify = Integer.parseInt(args[0]);
        System.out.println("");
        System.out.println("The Number " + numToVerify + " is power of two " +
                checkPowerOfTwo(numToVerify));
    }

    static {
        IntStream.rangeClosed(1, 32).forEach(num -> twoPowerIntSet.add(
                (int) Math.pow(2, num)));
    }

    private static boolean checkPowerOfTwo(int num) {
        return twoPowerIntSet.contains(num);
    }

}
