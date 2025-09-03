package com.java8.examples;

import java.util.*;

public class LongestString {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("Java", "SpringBoot", "Microservices", "API");

        String longest = words.stream()
                .max(Comparator.comparingInt(String::length))
                .orElse("No words");

        System.out.println("Longest word: " + longest);
    }
}

