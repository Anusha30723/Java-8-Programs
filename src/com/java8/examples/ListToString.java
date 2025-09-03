package com.java8.examples;
//Java 8 Program to Convert a List of Integers to a Comma-Separated String


import java.util.*;
import java.util.stream.*;

public class ListToString {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5);
        String result = nums.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", "));

        System.out.println("Comma-separated: " + result);
    }
}
