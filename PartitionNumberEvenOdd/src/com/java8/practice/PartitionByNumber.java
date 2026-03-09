package com.java8.practice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class PartitionByNumber {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6);

        Map<Boolean, List<Integer>> mapNumbers =
                numbers.stream().collect(Collectors.partitioningBy(n->n%2==0));

        System.out.println(mapNumbers);
    }
}