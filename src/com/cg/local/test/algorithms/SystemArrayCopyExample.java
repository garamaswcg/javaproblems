package com.cg.local.test.algorithms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SystemArrayCopyExample {

    public static void main(String[] args) {
        System.out.println();
        int[] arr = {5, 2, -1, 0, 3};
        int length = 3;
        System.out.println("Max Sum is " + getMaximumSum(arr, length));
        int[] newarr = {1, 4, 2, 10, 23, 3, 1, 0, 20};
        int newLength = 4;
        System.out.println();
        System.out.println("Max Sum for new Array is " + getMaximumSum(newarr, newLength));
    }

    private static int getMaximumSum(int[] array, int subArrayLength) {
        int[] subArray = new int[subArrayLength];
        int startIndex = 0;
        int sourceArrayLength = array.length;
        List<Integer> sumList = new ArrayList<>();
        int subArrayLengthIndex = startIndex + subArrayLength;
        while (subArrayLengthIndex <= sourceArrayLength) {
            System.arraycopy(array, startIndex, subArray, 0, subArrayLength);
            sumList.add(Arrays.stream(subArray).sum());
            ++startIndex;
            subArrayLengthIndex = startIndex+subArrayLength;
        }
        return sumList
                .stream()
                .mapToInt(Integer::intValue)
                .max()
                .getAsInt();
    }
}
