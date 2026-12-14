package extrawork;
import  java.util.Scanner;
public class q9 {
    public static void main(String[] args) {
Scanner input = new Scanner(System.in);
        System.out.println("plz enter a positive whole number");
        int x = input.nextInt();
        for (int i = 0;i<x;i++){
            if ((i%2)==0){
                System.out.println(i);
            }
        }
    }
}
