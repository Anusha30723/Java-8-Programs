package com.java8.examples;

//Grouping Elements by Length
import java.util.*;
import java.util.stream.*;

public class GroupByLength {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("cat", "dog", "elephant", "bat");
        Map<Integer, List<String>> grouped = words.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println(grouped);
    }
}

