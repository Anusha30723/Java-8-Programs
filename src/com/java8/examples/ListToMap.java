package com.java8.examples;
//Convert List to Map Using Stream API
import java.util.*;
import java.util.stream.*;

public class ListToMap {
    public static void main(String[] args) {
        List<String> items = Arrays.asList("apple", "banana", "cherry");
        Map<String, Integer> map = items.stream()
            .collect(Collectors.toMap(item -> item, item -> item.length()));
        System.out.println(map);
    }
}