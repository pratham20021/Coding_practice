package Intermediateops.filter;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.*;

public class DuplicateString {
    public static void main(String[] args) {
        List<String> list1 = Arrays.asList(
                "Aarav",
                "Sneha",
                "Rohan",
                "Aarav",
                "Kavya",
                "Sneha",
                "Aman"
        );
      List<String> sortednames = list1.stream()
              .distinct().collect(Collectors.toUnmodifiableList());
        System.out.println(sortednames);
    }
}
