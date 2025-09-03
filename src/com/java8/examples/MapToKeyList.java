package com.java8.examples;

//Java 8 Program to Convert a Map to a List of Keys

import java.util.*;
import java.util.stream.*;

public class MapToKeyList {
    public static void main(String[] args) {
        Map<String, Integer> map = Map.of("A", 1, "B", 2, "C", 3);

        List<String> keys = map.entrySet().stream()
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        System.out.println("Keys: " + keys);
    }
}
