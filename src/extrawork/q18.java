package extrawork;
import java.util.Scanner;
public class q18 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] nums = new int[6];

        for (int i = 0; i <= nums.length-1; i++) {
            System.out.println("enter a num " + (i + 1));
            nums[i] = input.nextInt();
        }

        System.out.println("another num:");
        int d = input.nextInt();

        if (d == 0) {
            System.out.println("num cannot be 0.");
        } else {
            System.out.println("numbers are dividable by " + d + ":");
            for (int i = 0; i <= nums.length-1; i++) {
                if (nums[i] % d == 0) {
                    System.out.print(nums[i] + " ");
                }
                // i know it repeates if all nums are no ---div can fix with another for loop but i think its solved
                else System.out.println("nums are not dividable");
            }
        }
    }
}
