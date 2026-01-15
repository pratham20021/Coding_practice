package common;
import java.util.Scanner;

public class ArmstrongNumber {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n, arg, sum = 0, r;

        n = sc.nextInt();
        arg = n;

        while (n > 0) {
            r = n % 10;
            sum = sum + (r * r * r);
            n = n / 10;
        }

        if (arg == sum) {
            System.out.println("This is an Armstrong number");
        } else {
            System.out.println("This is NOT an Armstrong number");
        }
    }
}
