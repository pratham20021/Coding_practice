package Intermediateops.filter.map;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class MapInteger {

    public static void main(String[] args) {
        List<Integer> num = Arrays.asList(1, 2, 3, 4, 4);
        System.out.println(num);

        //multiply each number using map
        List<Integer> Multipliednum =
                num.stream()
                        .map(e->e*2)
                        .collect(Collectors.toList());
        System.out.println(Multipliednum);
    }
}
