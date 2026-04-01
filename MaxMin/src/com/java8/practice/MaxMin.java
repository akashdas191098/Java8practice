package com.java8.practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class MaxMin {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 20, 30, 5, 15);

        Optional<Integer> max = list.stream().max(Integer::compare);

        Integer secondMax = list.stream().sorted(Comparator.reverseOrder())
                        .skip(1).findFirst().get();

        System.out.println("Max value : "+max.get());

        Optional<Integer> min = list.stream().min(Integer::compare);

        System.out.println("Max value : "+min.get());
    }
}