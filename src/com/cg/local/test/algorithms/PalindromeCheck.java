package com.cg.local.test.algorithms;

public class PalindromeCheck {

    public static boolean isPalindrome(String s) {

        String reverseString = new StringBuilder(s).reverse().toString();
        // If no mismatch is found, return 1 (palindrome)
        return reverseString.equalsIgnoreCase(s);
    }

    public static void main(String[] args) {
        String s = "Malayalam";
        System.out.println(isPalindrome(s));
    }
}
