package Intermediateops.filter.flatmap;

import java.util.Arrays;
import java.util.List;
import java.util.stream.*;

public class findfruitstartA {
    public static void main(String[] args) {
        List<List<String>> fruit = Arrays.asList(
                Arrays.asList("apple","banana","kivi"),
                Arrays.asList("pineapple","avacado","chikoo"),
                Arrays.asList("Dragonfruit","apricot","mango"),
                Arrays.asList("alesss","grapes","papaya"));

        List<String> list2 =  fruit.stream()
                .flatMap(e->e.stream())
                .filter(e->e.startsWith("a"))
                .collect(Collectors.toList());
        System.out.println(list2);


    }
}
