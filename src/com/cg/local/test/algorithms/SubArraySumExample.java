package com.cg.local.test.algorithms;

public class SubArraySumExample {

    public static void main(String args[]) {
        System.out.println("");
        int arr[] = {5, 2, -1, 0, 3};
        int length = 3;
        System.out.println("Max Sum is "+getMaximumSum(arr,length));;
        int newarr[] = {1, 4, 2, 10, 23, 3, 1, 0, 20};
        int newLength = 4;
        System.out.println("");
        System.out.println("Max Sum for new Array is "+getMaximumSum(newarr,newLength));;
    }

    private static int getMaximumSum(int[] array, int subArrayLength) {
        subArrayLength = --subArrayLength;
        int startIndex = 0;
        int arrayLength = array.length-1;
        int subArrayLengthIndex = startIndex + subArrayLength;
        int summarizedSum = 0;
        while(subArrayLengthIndex<= arrayLength) {
            int sum = 0;
            for(int i = startIndex; i<=subArrayLengthIndex; i++) {
                sum = sum + array[i];

            }
            summarizedSum = sum>summarizedSum?sum: summarizedSum;
            ++startIndex;
            subArrayLengthIndex = startIndex + subArrayLengthIndex;
        }
        return summarizedSum;
    }
}
