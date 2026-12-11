package secondassigment;/* hello eng abd alrahmn all code written by hand plz if you have
any comments or tips related to syntax logic or the approach plz feel free to share
* */
import java.util.Scanner;
public class Q5 {
    public static void main(String[] args) {
//
        Scanner user_input = new Scanner(System.in);
        System.out.println("plz enter a whole number");
        int num = user_input.nextInt();
        if (num % 2 == 0) {
            System.out.println("the number is even");
        }
        else {
            System.out.println("the number is false");
        }

    }
}

