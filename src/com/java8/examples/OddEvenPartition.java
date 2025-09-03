package com.java8.examples;
//Separate Odd and Even Numbers
import java.util.*;
import java.util.stream.*;

public class OddEvenPartition {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(10, 15, 20, 25, 30);
        Map<Boolean, List<Integer>> result = nums.stream()
            .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println("Even: " + result.get(true));
        System.out.println("Odd: " + result.get(false));
    }
}

