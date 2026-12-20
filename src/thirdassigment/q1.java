package thirdassigment;
import java.util.Scanner;
public class q1 {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
//     I think we can add error handling but we assume input is correct
        System.out.println("plz enter the deleviry time in minuts (non-negative whole number)");
        int time = input.nextInt();
        if (time>= 0 && time <=30){
            System.out.println("On time");
        } else if (time>= 31 && time <=60) {
            System.out.println("Slight delay");
        } else if (time > 60) {
            System.out.println("Late");
        }
        else System.out.println("number must be positive ");


    }
}
