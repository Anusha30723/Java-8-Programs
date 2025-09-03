package com.java8.examples;
//Java 8 Program to Add Prefix and Suffix to a String Using StringJoiner

import java.util.StringJoiner;

public class PrefixSuffixJoiner {
    public static void main(String[] args) {
        StringJoiner joiner = new StringJoiner(", ", "#", "#");
        joiner.add("Java").add("Python").add("Go");
        System.out.println(joiner); // Output: #Java, Python, Go#
    }
}
