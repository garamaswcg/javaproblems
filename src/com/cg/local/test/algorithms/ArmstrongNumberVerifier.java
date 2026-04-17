package com.cg.local.test.algorithms;

public class ArmstrongNumberVerifier {

    public static void main(String[] args) {
        String argVal = args[0];
        int no = Integer.parseInt(argVal);
        String status = isArmstrongNumber(argVal) ? " IS AN " : " IS NOT AN ";
        System.out.println("");
        System.out.println("The Number " + argVal + status + "Armstrong Number");
    }

    private static boolean isArmstrongNumber(String numInString) {
        int numSize = numInString.length();
        int stringNum = numInString.chars()
                .mapToObj(c -> (char) c)
                .map(a -> a - '0')
                .map(a -> (int) Math.pow(a, numSize))
                .mapToInt(Integer::intValue)
                .sum();
        int num = Integer.parseInt(numInString);
        return num == stringNum;
    }
}
