package org.example;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        System.out.println(checkForPalindrome("I did, did I?"));
        System.out.println(checkForPalindrome("hello"));
        System.out.println(convertDecimalToBinary(13));

        WorkintechList<String> list = new WorkintechList<>();
        list.add("Mehmet");
        list.add("Mehmet");
        list.add("Ali");
        list.sort();
        System.out.println(list);
    }

    public static boolean checkForPalindrome(String text) {
        Deque<Character> stack = new ArrayDeque<>();
        StringBuilder cleaned = new StringBuilder();
        for (char c : text.toLowerCase(Locale.ENGLISH).toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                cleaned.append(c);
                stack.push(c);
            }
        }
        for (char c : cleaned.toString().toCharArray()) {
            if (c != stack.pop()) {
                return false;
            }
        }
        return true;
    }

    public static String convertDecimalToBinary(int number) {
        if (number == 0) {
            return "0";
        }
        Deque<Integer> stack = new ArrayDeque<>();
        int remaining = Math.abs(number);
        while (remaining > 0) {
            stack.push(remaining % 2);
            remaining /= 2;
        }
        StringBuilder binary = new StringBuilder(number < 0 ? "-" : "");
        while (!stack.isEmpty()) {
            binary.append(stack.pop());
        }
        return binary.toString();
    }
}
