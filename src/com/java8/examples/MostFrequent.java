package com.java8.examples;

//Filter and Join Strings
import java.util.*;
import java.util.stream.*;
import java.util.function.Function;
public class MostFrequent{
    public static void main(String[] args) {
        List<String> items = Arrays.asList("apple", "banana", "apple", "orange", "banana", "apple");

        String mostFrequent = items.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);

        System.out.println("Most frequent: " + mostFrequent);
    }
}

