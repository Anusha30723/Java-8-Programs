package com.java8.examples;
//Java 8 Program to Reverse a List Using Streams

import java.util.*;
import java.util.stream.*;

public class ReverseList {
    public static void main(String[] args) {
        List<String> items = Arrays.asList("A", "B", "C", "D");

        List<String> reversed = IntStream.rangeClosed(1, items.size())
                .mapToObj(i -> items.get(items.size() - i))
                .collect(Collectors.toList());

        System.out.println("Reversed List: " + reversed);
    }
}
