package com.java8.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class LengthThanFive {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Akash","Prajit","Subho","Soumyajit","Abhyudaya");

        List<String> namesq = names.stream()
                .filter(n->n.length()>5)
                .collect(Collectors.toList());

        System.out.println(namesq);
    }
}