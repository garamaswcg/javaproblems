package com.cg.local.test.algorithms;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.List;

public class AddArrayElement {

    public static void main(String args[]) {
        //initialize array
        int[] array = { 1 , 2 , 3 , 4 , 5 , 6 , 7 , 8 , 9 , 10 };
        //initialize new array with extra length
        int[] modArray = new int[array.length+1];

        //copy elements from array to modArray
        System.arraycopy(array,0,modArray,0,array.length);
        int modArrayLengthIndex = modArray.length-1;
        //assign value 50 to the last element in modArray
        modArray[modArrayLengthIndex] = 50;

        //print array elements
        System.out.println("");
        System.out.println("Printing array elements");
        Arrays.stream(array).forEach(System.out::println);

        //print modArray elements
        System.out.println("");
        System.out.println("Printing modArray elements");
        Arrays.stream(modArray).forEach(System.out::println);

        System.out.println("");
        System.out.println("Modifying array elements with Streams");
        List<Integer> integerList = Arrays.stream(array)
                .mapToObj(a->Integer.valueOf(a))
                .collect(Collectors.toList());
        integerList.add(50);
        modArray = integerList.stream().mapToInt(a->a.intValue())
                .toArray();
        System.out.println("Printing modArray elements in new fashion");
        Arrays.stream(modArray).forEach(System.out::println);
    }
}
