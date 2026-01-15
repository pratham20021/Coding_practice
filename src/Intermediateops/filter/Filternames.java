package Intermediateops.filter;
import java.util.*;
import java.util.stream.*;
public class Filternames {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("prathamesh","aman","harh","Subodh","nayan","saiaj");

        System.out.println(names);

        List<String> length = names.stream()
                .filter(e->e.length()>7)
                .collect(Collectors.toList());

        System.out.println(length);
    }
}



