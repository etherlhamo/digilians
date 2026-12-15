package extrawork;
import java.util.Scanner;
public class q15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("enter a positive num:");
        int original = input.nextInt();

        int num = original;
        int reversed = 0;
        while (num > 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num = num / 10;
        }
        if (reversed == original) {
            System.out.println("Palindrome");
        } else {
            System.out.println("wrong");
        }
    }
}
