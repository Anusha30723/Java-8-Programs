package com.java8.examples;
//Sort List in Reverse Order
import java.util.*;
import java.util.stream.*;

public class ReverseSort {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("Mango", "Apple", "Banana");
        List<String> sorted = fruits.stream()
            .sorted(Comparator.reverseOrder())
            .collect(Collectors.toList());
        System.out.println(sorted);
    }
}
