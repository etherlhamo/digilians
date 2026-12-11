package secondassigment;

import java.util.Scanner;

public class Q6 {
    public static void main(String[] args) {
        Scanner user_input = new Scanner(System.in);
        System.out.println("plz enter the full mark");
        int mark = user_input.nextInt();
        if (mark >= 50) {
            System.out.println("pass");
        }
        else {
            System.out.println("fail");
        }

    }
}



