package extrawork;
import  java.util.Scanner;
public class q8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("plz enter a positive number");
        int num = input.nextInt();
        for (int i =1;i<=num ;i++){
            System.out.print("--" + i);
        }

    }
}
