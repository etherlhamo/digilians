package extrawork;
import java.util.Scanner;
public class q13 {
    public static void main(String[] args) {
        int sum = 0;
        Scanner input = new Scanner(System.in);
        while (sum >= 0) {
            System.out.println("enter a number plz program ends if you enter 0");
            int num = input.nextInt();

            sum += num;
            System.out.println("sum = "+sum);

            if (num == 0) {
                break;
            }
        }
        System.out.println("final sum = " +sum);

    }}
