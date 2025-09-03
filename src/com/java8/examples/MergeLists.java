package com.java8.examples;
//Java 8 Program to Merge Two Lists and Remove Duplicates

import java.util.*;
import java.util.stream.*;

public class MergeLists {
    public static void main(String[] args) {
        List<String> list1 = Arrays.asList("Java", "Python", "C++");
        List<String> list2 = Arrays.asList("Python", "Go", "JavaScript");

        List<String> merged = Stream.concat(list1.stream(), list2.stream())
                .distinct()
                .collect(Collectors.toList());

        System.out.println("Merged List: " + merged);
    }
}
