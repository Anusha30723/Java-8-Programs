package com.java8.examples;
//Filter and Join Strings

import java.util.*;
import java.util.stream.*;

public class FilterJoin {
    public static void main(String[] args) {
        List<String> cities = Arrays.asList("Delhi", "Mumbai", "Chennai", "Kolkata","Coimbatore");
        String result = cities.stream()
            .filter(c -> c.startsWith("C"))
            .collect(Collectors.joining(", "));
        System.out.println("Filtered cities: " + result);
    }
}

