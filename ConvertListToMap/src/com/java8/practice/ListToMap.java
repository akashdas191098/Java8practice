package com.java8.practice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class ListToMap {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Akash", "John", "Alex");

        Map<String,Integer> map = names.stream()
                .collect(Collectors.toMap(n->n,n->n.length()));

        System.out.println(map);
    }
}