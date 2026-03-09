package com.java8.practice;

import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class EvenOdd {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9);

        System.out.println("Even");
        list.stream().filter(n->n%2==0).forEach(System.out::println);

        System.out.println("Odd");
        list.stream().filter(n->n%2!=0).forEach(System.out::println);
    }
}