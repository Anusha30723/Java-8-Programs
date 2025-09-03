package com.java8.examples;

//Second highest element in list
import java.util.*;
import java.util.stream.*;
import java.util.*;
public class SecondHighest {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(10, 45, 32, 67, 89, 67);
        int second = nums.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElseThrow();
        System.out.println("Second highest: " + second);
    }
}


