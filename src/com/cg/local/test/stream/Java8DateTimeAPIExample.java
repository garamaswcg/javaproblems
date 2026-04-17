package com.cg.local.test.stream;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Java8DateTimeAPIExample
{
    public static void main(String[] args)
    {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyy");

        //Today's date
        LocalDate today = LocalDate.now();
        System.out.println("Today : "+formatter.format(today));

        System.out.println("=====================");

        //Date after 1 week
        LocalDate afterOneWeek = today.plusWeeks(1);
        System.out.println("After 1 Week : "+formatter.format(afterOneWeek));

        //Date before 1 week
        LocalDate beforeOneWeek = today.minusWeeks(1);
        System.out.println("Before 1 Week : "+formatter.format(beforeOneWeek));

        System.out.println("=====================");

        //Date after 1 month
        LocalDate afterOneMonth = today.plusMonths(1);
        System.out.println("After 1 Month : "+formatter.format(afterOneMonth));

        //Date before 1 month
        LocalDate beforeOneMonth = today.minusMonths(1);
        System.out.println("Before 1 Month : "+formatter.format(beforeOneMonth));

        System.out.println("=====================");

        //Date after 1 year
        LocalDate afterOneYear = today.plusYears(1);
        System.out.println("After 1 Year : "+formatter.format(afterOneYear));

        //Date before 1 year
        LocalDate beforeOneYear = today.minusYears(1);
        System.out.println("Before 1 Year : "+formatter.format(beforeOneYear));
    }
}