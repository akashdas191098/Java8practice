package com.java8.practice;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class FIndDuplicate {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,3,5,6,2,7);

        Set<Integer> set = new HashSet<>();

        list.stream().filter(n->!set.add(n))
                .forEach(System.out::println);
    }
}