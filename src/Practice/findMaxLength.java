//package Practice;
//
//import java.util.Arrays;
//
//public class findMaxLength {
//    public static void main(String[] args) {
//
//        String[] words = {"Java", "SpringBoot", "Kafka", "API", "Microservices"};
//
//        int maxLength = Arrays.stream(words)
//                .mapToInt(String::length)
//                .max()
//                .getAsInt();
//
//        System.out.println("Max Length = " + maxLength);
//    }
//}

package Practice;

import java.util.Arrays;

public class findMaxLength {
    public static void main(String[] args) {

        String[] words = {"Java", "SpringBoot", "Kafka", "API", "Microservices"};

        System.out.println("Array: " + Arrays.toString(words));

        Integer[] lengths = Arrays.stream(words)
                .map(String::length)
                .toArray(Integer[]::new);
        System.out.println(Arrays.toString(lengths));

        int maxLength = Arrays.stream(words)
                .mapToInt(String::length)
                .max()
                .getAsInt();

        System.out.println("Max Length = " + maxLength);
    }
}

