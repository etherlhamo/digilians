package thirdassigment;
import java.util.Scanner;
public class q2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int counter =0;
        for (int i = 1; i<=4; i++ ){
            System.out.println("plz enter non negative number");
            int seat = input.nextInt();
            input.nextLine();
            if (seat >=3 ){
                counter++;

            }
        }
        System.out.println("the number of qualifying rows is "+ counter);}
}
