package extrawork;
import java.util.Scanner;
public class q16 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] nums = new int[5];
        for (int i = 0; i <= nums.length-1; i++) {
            System.out.println("enter a num " + (i + 1) + ":");
            nums[i] = input.nextInt();
        }
        System.out.println("The elements are:");
        for (int i = 0; i <= nums.length-1; i++) {
            System.out.print(nums[i] + " ");
    }
}
}
