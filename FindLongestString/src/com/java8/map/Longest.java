package com.java8.map;

import java.util.Arrays;
import java.util.Comparator;

public class Longest {
    public static void main(String[] args) {
        String s = "My name is Akash Das";

        //String[] array = s.split(" ");

        Integer length = Arrays.stream(s.split(" "))
                .sorted(Comparator.comparingInt(String::length).reversed())
                .skip(1)
                .findFirst().get().length();

        Integer maxLength =Arrays.stream(s.split(" "))
                .max(Comparator.comparingInt(String::length)).get().length();

        System.out.println("Second longest : "+length);
        System.out.println("longest : "+maxLength);
    }
}
