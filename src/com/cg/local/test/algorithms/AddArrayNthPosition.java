package com.cg.local.test.algorithms;

import java.util.Arrays;

public class AddArrayNthPosition {
    public static void main(String args[]) {
        int n = Integer.parseInt(args[0]);
        System.out.println("n is "+n);
        //initialize array
        int[] array = { 1 , 2 , 3 , 4 , 5 , 6 , 7 , 8 , 9 , 10 };
        int arrayLength = array.length;
        //initialize new array with extra length
        int[] modArray = new int[arrayLength+1];
        int modArrayLength = modArray.length;
        System.out.println("modArrayLength is "+modArrayLength);
        if(n<modArrayLength) {
            if(n==arrayLength) {
                System.arraycopy(array,0,modArray,0,array.length);
            } else {
                System.arraycopy(array,0,modArray,0,n);
                int newIndex = n + 1;
                int destPos = array.length - n;
                System.arraycopy(array,n,modArray,newIndex,destPos);
            }
            modArray[n] = 50;
            System.out.println(" ");
            System.out.println(" Printing after copy ");
            Arrays.stream(modArray).forEach(System.out::println);
        } else {
            System.out.println(" ");
            System.out.println(" Can't copy since n is not in index ");

        }

    }
}
