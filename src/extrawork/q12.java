package extrawork;
import java.util.Scanner;
public class q12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("plz enter a positive number");
        int n = input.nextInt();
        input.nextLine();
        int sum =1;
        for (int i = 1; i<=n-1;i++){
            sum*= i;

        }
        System.out.println(n + "! = " + sum);
    }
}
