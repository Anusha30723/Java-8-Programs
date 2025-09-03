package com.java8.examples;
//Flatten List of Lists
import java.util.*;
import java.util.stream.*;

public class FlattenList {
    public static void main(String[] args) {
        List<List<String>> nested = Arrays.asList(
            Arrays.asList("A", "B"),
            Arrays.asList("C", "D")
        );
        List<String> flat = nested.stream()
            .flatMap(List::stream)
            .collect(Collectors.toList());
        System.out.println(flat);
    }
}
