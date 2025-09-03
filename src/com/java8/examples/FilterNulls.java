package com.java8.examples;

//Filter Null Values
import java.util.*;
import java.util.stream.*;
public class FilterNulls {
    public static void main(String[] args) {
        List<String> items = Arrays.asList("Java", null, "Python", null, "Go");
        List<String> filtered = items.stream()
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        System.out.println(filtered);
    }
}

