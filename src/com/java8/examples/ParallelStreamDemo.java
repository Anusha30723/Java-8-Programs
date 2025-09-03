package com.java8.examples;

//Parallel Stream Example
import java.util.*;

public class ParallelStreamDemo {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");
        names.parallelStream()
                .forEach(name -> System.out.println(Thread.currentThread().getName() + " - " + name));
    }
}

