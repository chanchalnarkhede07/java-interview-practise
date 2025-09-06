package com.demo;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<String> list = List.of("MADAM", "LEVEL", "CONTENT", "NEW", "OLD");

        list.stream()
             //   .map(e -> new StringBuilder(e))
                .filter(e ->e.equalsIgnoreCase(new StringBuilder(e).reverse().toString()))
                .forEach(System.out::println);


        List<String> newList = new ArrayList<>();
        for (String s : list) {
            char[] chararray = s.toCharArray();
            boolean flag = true;
            for (int i = 0, j = chararray.length - 1; i < chararray.length; i++, j--) {
                if (chararray[i] != chararray[j]) {
                    flag = false;
                }
            }
            if (flag) {
                String s1 = new String(chararray);
                newList.add(s1);
            }

        }
        System.out.println(newList);


    }
}