package extrawork;
import java.util.Scanner;
public class q19 {

        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            int[] numbers = new int[6];

            for (int i = 0; i < numbers.length; i++) {
                System.out.print("enter num " + (i + 1) + ": ");
                numbers[i] = input.nextInt();
            }

            int max = numbers[0];
            int evenCount = 0;

            for (int i = 0; i < numbers.length; i++) {
                if (numbers[i] > max) {
                    max = numbers[i];
                }
                if (numbers[i] % 2 == 0) {
                    evenCount++;
                }
            }
            System.out.println("Max: " + max);
            System.out.println("Even: " + evenCount);
    }}

