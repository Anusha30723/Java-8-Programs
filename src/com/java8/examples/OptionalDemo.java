package com.java8.examples;
//Use Optional to Avoid Null
import java.util.*;

public class OptionalDemo {
    public static void main(String[] args) {
        Optional<String> name = Optional.ofNullable(null);
        System.out.println(name.orElse("Default Name"));
    }
}
