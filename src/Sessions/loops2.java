package Sessions;
import java.util.Scanner;
public class loops2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the range of numbers");
        int range = input.nextInt();
        int small = range; //// make it a big number not range  is right if the numbers are sorted

        input.nextLine();
        int sum = 0;
        int biggest = 0;

        int num = 0;
        for (int s=1; s<=range;s++)
        {
            System.out.println("Plz enter each number");
            num = input.nextInt();
            input.nextLine();

            sum += num;
            if (num > biggest){
                biggest = num;}

            if (num< small) {
                small =num;
            }
        }
        System.out.println("biggest " +biggest + "sum " + sum + " smallest "+ small);
    }
}
