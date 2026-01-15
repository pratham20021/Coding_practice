package Intermediateops.filter.Limit;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class First3num {
    public static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(5,8,4,6,3,9,2,4,3,1,0);
        List<Integer> list2 = list1.stream()
                .sorted(Comparator.reverseOrder())
                .distinct()
                .collect(Collectors.toList());
        System.out.println(list2);
    }
}
