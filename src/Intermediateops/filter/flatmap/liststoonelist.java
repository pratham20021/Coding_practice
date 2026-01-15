package Intermediateops.filter.flatmap;

import java.util.ArrayList;
import java.util.*;
import java.util.stream.Collectors;

public class liststoonelist {
    public static void main(String[] args) {
        List<List<String>> list = Arrays.asList(
                Arrays.asList("apple","banana","kivi"),
                Arrays.asList("pineapple","avacado","chikoo"),
                Arrays.asList("Dragonfruit","apricot","mango"),
                Arrays.asList("alesss","grapes","papaya"));
        System.out.println(list);
        // using flatmap convert multiple list into one single list

        System.out.println("-------------------------------------");

        //  System.out.println(list.stream().flatMap(l->l.stream()).collect(Collectors.toList()));
        System.out.println("-------------------------------------");
        List<String> list2 = list.stream()
                .flatMap(List::stream)//.flatMap(l->l.stream()) can also be used
                .collect(Collectors.toList());
        System.out.println(list2);
    }
}
