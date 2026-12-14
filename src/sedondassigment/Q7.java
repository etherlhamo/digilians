package sedondassigment;

import java.util.Scanner;

// i noticed through self study that i may need to close the input for performance issues
public class Q7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter a number: ");
        int num = input.nextInt();

        if (num > 0) {
            System.out.println("positive");
        } else if (num < 0) {
            System.out.println("negative");
        } else {
            System.out.println("the number is zero");
        }
       // input.close();//
    }
}
