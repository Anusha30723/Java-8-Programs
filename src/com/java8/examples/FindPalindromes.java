package com.java8.examples;
//Java 8 Program to Find Palindromes in a List

import java.util.*;
import java.util.stream.*;

public class FindPalindromes {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("madam", "racecar", "apple", "level");

        List<String> palindromes = words.stream()
                .filter(word -> word.equals(new StringBuilder(word).reverse().toString()))
                .collect(Collectors.toList());

        System.out.println("Palindromes: " + palindromes);
    }
}
