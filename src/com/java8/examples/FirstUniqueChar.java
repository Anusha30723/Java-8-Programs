package com.java8.examples;
//first non repeated element

import java.util.*;
import java.util.function.Function;
import java.util.stream.*;
public class FirstUniqueChar {
    public static void main(String[] args) {
        String input = "stress";
        Character result = input.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
        System.out.println("First non-repeated character: " + result);
    }
}


