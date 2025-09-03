package com.java8.examples;
//Java 8 Program to Find Common Elements Between Two Lists

import java.util.*;
import java.util.stream.*;

public class CommonElements {
    public static void main(String[] args) {
        List<String> list1 = Arrays.asList("Java", "Python", "C++");
        List<String> list2 = Arrays.asList("Python", "Go", "Java");

        List<String> common = list1.stream()
                .filter(list2::contains)
                .collect(Collectors.toList());

        System.out.println("Common Elements: " + common);
    }
}
