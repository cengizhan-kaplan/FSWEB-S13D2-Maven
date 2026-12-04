package org.example;

public class Main {

    public static void main(String[] args) {
        System.out.println(isPalindrome(-1221));      // true
        System.out.println(isPalindrome(707));        // true
        System.out.println(isPalindrome(11212));      // false

        System.out.println(isPerfectNumber(6));       // true
        System.out.println(isPerfectNumber(28));      // true
        System.out.println(isPerfectNumber(5));       // false
        System.out.println(isPerfectNumber(-1));      // false

        System.out.println(numberToWords(123));       // One Two Three
        System.out.println(numberToWords(1010));      // One Zero One Zero
        System.out.println(numberToWords(-12));       // Invalid Value
    }

    // Palindrom sayı
    public static boolean isPalindrome(int number) {
        long original = Math.abs((long) number);
        long temp = original;
        long reversed = 0;

        while (temp > 0) {
            reversed = reversed * 10 + temp % 10;
            temp /= 10;
        }
        return original == reversed;
    }

    // Mükemmel sayı
    public static boolean isPerfectNumber(int number) {
        if (number < 1) {
            return false;
        }
        int sum = 0;
        for (int i = 1; i <= number / 2; i++) {
            if (number % i == 0) {
                sum += i;
            }
        }
        return sum == number;
    }

    // Sayıları kelimelere dök
    public static String numberToWords(int number) {
        if (number < 0) {
            return "Invalid Value";
        }
        if (number == 0) {
            return "Zero";
        }

        String[] words = {"Zero", "One", "Two", "Three", "Four",
                "Five", "Six", "Seven", "Eight", "Nine"};

        String digits = String.valueOf(number);
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < digits.length(); i++) {
            if (i > 0) {
                result.append(" ");
            }
            result.append(words[digits.charAt(i) - '0']);
        }
        return result.toString();
    }
}