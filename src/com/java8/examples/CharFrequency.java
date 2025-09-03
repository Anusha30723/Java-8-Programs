package com.java8.examples;
//Frequency of Characters in a String
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class CharFrequency {
    public static void main(String[] args) {
        String input = "Java 8 Rocks";
        Map<Character, Long> freq = input.chars()
            .mapToObj(c -> (char) c)
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(freq);
    }
}
