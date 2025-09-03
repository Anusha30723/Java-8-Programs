package com.java8.examples;
//Java 8 Program to Count Vowels in a String

import java.util.*;

public class VowelCount {
    public static void main(String[] args) {
        String input = "Java 8 is awesome";
        long count = input.toLowerCase().chars()
                .filter(c -> "aeiou".indexOf(c) != -1)
                .count();

        System.out.println("Vowel count: " + count);
    }
}
