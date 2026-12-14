package com.java8.practice;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class FIndDuplicate {
    public static void main(String[] args) {
//        List<Integer> list = Arrays.asList(1,2,3,4,3,5,6,2,7);
//
//        Set<Integer> set = new HashSet<>();
//
//        list.stream().filter(n->!set.add(n))
//                .forEach(System.out::println);

        List<String> words = Arrays.asList("Akash","Amit","Amit","Akash","Anupal","Tridip","Manoj");

//        Set<String> setString = new HashSet<>();
//
//        words.stream().filter(n->!setString.add(n))
//                .forEach(System.out::println);

        Map<String,Long> result =words.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        //result.forEach((k, v) -> System.out.println("Key : " + k + ", Value : " + v));

        result.entrySet().stream().filter(n->n.getValue()>1).forEach(System.out::println);
    }
}