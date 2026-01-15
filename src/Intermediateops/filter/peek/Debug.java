package Intermediateops.filter.peek;

import java.util.*;
import java.util.stream.*;
public class Debug {
    public static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(1,2,3,4);
        List<Integer> Multiplies = list1.stream()
                .peek(e -> System.out.println("original:-" + e))
                .map(e -> e * 2)
                .peek(e -> System.out.println("after:-" + e))
                .collect(Collectors.toList());
        System.out.println(Multiplies);
    }
}
