package com.java8.examples;

//Sum of Even Numbers

import java.util.*;

public class SumEven {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(2, 5, 8, 11, 14);
        int sum = nums.stream()
                .filter(n -> n % 2 == 0)
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println("Sum of even numbers: " + sum);
    }
}

