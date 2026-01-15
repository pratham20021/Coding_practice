package Intermediateops.filter.sorted;

import java.util.*;
import java.util.stream.*;

public class SortedNumbers {
    public static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(5,8,4,6,3,9,2,4,3,1,0);
        List<Integer> list2 = list1.stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println(list2);

    }
}
