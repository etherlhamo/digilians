package extrawork;
import java.util.Scanner;
public class q20 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[6];
        for (int i = 0; i <= numbers.length-1; i++) {
            System.out.print("enter number " + (i + 1));
            numbers[i] = input.nextInt();
        }
        System.out.print("enter the target  to search for: ");
        int target = input.nextInt();

        int count = 0;
        for (int i = 0; i <= numbers.length-1; i++) {
            if (numbers[i] == target) {
                System.out.println("found at index: " + i);
                count++;
            }
        }

        if (count > 0) {
            System.out.println("Count= " + count);
        } else {
            System.out.println("doesn't exist");
        }
    }
}
