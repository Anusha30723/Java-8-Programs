package com.java8.examples;
//Find First Element Greater Than 50
import java.util.*;

public class FirstGreaterThan50 {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(10, 20, 60, 80);
        Optional<Integer> first = nums.stream()
            .filter(n -> n > 50)
            .findFirst();
        first.ifPresent(System.out::println);
    }
}
