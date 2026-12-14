package extrawork;
import java.util.Scanner;
public class q11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("plz enter a number");
        int x = input.nextInt();
        input.nextLine();
        for (int i =1; i<=12;i++){
            System.out.println("number "+ i +"* "+x+ "= "+ (x*i) );
        }
    }
}
