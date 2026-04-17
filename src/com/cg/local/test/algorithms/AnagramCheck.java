package com.cg.local.test.algorithms;

import java.util.Arrays;

public class AnagramCheck {

    public static void main(String args[]) {
        String argVal = args[0].toLowerCase();
        String checkVal = args[1].toLowerCase();
        char[] stringOneArray = argVal.toCharArray();
        char[] stringTwoArray = checkVal.toCharArray();
        Arrays.sort(stringOneArray);
        Arrays.sort(stringTwoArray);
        System.out.println(Arrays.equals(stringOneArray,stringTwoArray));
    }
}
