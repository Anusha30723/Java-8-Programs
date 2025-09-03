package com.java8.examples;

//Convert List of Strings to Uppercase
import java.util.*;
import java.util.stream.*;

public class ToUpperCaseList {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("john", "jane", "doe");
        List<String> upper = names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println(upper);
    }
}

