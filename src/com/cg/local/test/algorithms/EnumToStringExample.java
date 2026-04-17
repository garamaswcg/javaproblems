package com.cg.local.test.algorithms;



public class EnumToStringExample {

    public static void main(String[] args) {
        DayOfWeek day = DayOfWeek.MONDAY;
        String dayString = day.name();
        System.out.println("Using name() method: " + dayString); // Output: MONDAY
    }
}

