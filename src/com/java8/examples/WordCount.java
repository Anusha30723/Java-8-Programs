package com.java8.examples;
//Count Words in a Sentence
import java.util.*;

public class WordCount {
    public static void main(String[] args) {
        String sentence = "Java 8 makes coding fun and functional";
        long count = Arrays.stream(sentence.split(" "))
            .count();
        System.out.println("Word count: " + count);
    }
}

