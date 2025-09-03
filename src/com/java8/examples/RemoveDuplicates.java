package com.java8.examples;
//Remove Duplicates from List
import java.util.*;
import java.util.stream.*;

public class RemoveDuplicates {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Java", "Python", "Java", "C++");
        List<String> unique = names.stream()
            .distinct()
            .collect(Collectors.toList());
        System.out.println(unique);
    }
}