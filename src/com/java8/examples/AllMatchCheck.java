package com.java8.examples;

//Check if All Elements Match a Condition
import java.util.*;

public class AllMatchCheck {
    public static void main(String[] args) {
        List<Integer> ages = Arrays.asList(22, 25, 30, 28);
        boolean allAdults = ages.stream()
                .allMatch(age -> age >= 18);
        System.out.println("All are adults: " + allAdults);
    }
}

