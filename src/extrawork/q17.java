package extrawork;
import java.util.Scanner;
public class q17 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[6];
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Enter num " + (i + 1) );
            numbers[i] = input.nextInt();
            sum += numbers[i];
        }

        double average = (double) sum / numbers.length;

        System.out.println(" sum= " + sum);
        System.out.println("average = " + average);
    }
}
