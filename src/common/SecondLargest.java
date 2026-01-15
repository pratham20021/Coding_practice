package common;


import java.util.Arrays;

public class SecondLargest{
    public static void main(String args[]){
        int[] arr={15,23,54,32,7,65,88,98,42,13,54,67,86};
        Arrays.sort(arr);

        int n=arr.length;
        System.out.println(Arrays.toString(arr));
        int SecondLargest = arr[n-2];
        System.out.println("the second largest number is "+SecondLargest);
    }
}


//public class SecondLargest {
//    public static void main(String[] args) {
//        int[] arr = {2,5,6,4,2,3,6,7,8,1,3,4,887,555,654,322,2334,2};
//
//        int largest = arr[0];
//        int SecondLargest = Integer.MIN_VALUE;
//
//        System.out.println("the given array is :" );
//        for(int i = 0; i < arr.length; i++){
//            System.out.println( arr[i] );
//        }
//        for(int i = 0; i < arr.length; i++){
//            if(arr[i] > largest){
//             largest= arr[i];
//            } else if (arr[i]>SecondLargest && arr[i] !=largest) {
//                SecondLargest = arr[i];
//            }
//        }
//        System.out.println("Second Largest is : " + SecondLargest);
//    }
//}

