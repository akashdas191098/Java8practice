package com.java8.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class NumberStartsWithDigit {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10,11,21,30);

        List<Integer> result = list.stream()
                .map(String::valueOf)
                .filter(s->s.startsWith("1"))
                .map(Integer::valueOf)
                .collect(Collectors.toList());

        System.out.println(result);
    }
}