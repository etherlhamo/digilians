package extrawork;
import java.util.Scanner;
public class q14 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter a positive integer:");
        int num = input.nextInt();
        int sum = 0;
        while (num > 0) {
            int digit = num % 10;
            sum += digit;
            num = num / 10;
        }

        System.out.println("sum of digits: " + sum);
    }
}
