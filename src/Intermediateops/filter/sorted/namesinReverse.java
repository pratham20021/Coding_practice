package Intermediateops.filter.sorted;

import java.util.*;
import java.util.stream.*;


public class namesinReverse {
    public static void main(String[] args) {
        List<String> list1 =  Arrays.asList("Aarav","charlie","bob","david");

        List<String>list2= list1.stream()
                .sorted((a,b)->b.compareTo(a))
                .collect(Collectors.toList());
        System.out.println(list2);










    }
}
