package Practice;
import java.util.*;
public class stringToIntegerArray {
    public static void main(String[] args) {

            String[] words = {"Java", "Spring", "Kafka", "API"};

            Integer[] lengths = Arrays.stream(words)
                    .map(String::length)
                    .toArray(Integer[]::new);

            System.out.println(Arrays.toString(lengths));
        }
    }


