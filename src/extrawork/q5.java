package extrawork;
import java.util.Scanner;
public class q5 {
    public static void main(String[] args) {
 Scanner input = new Scanner(System.in);
        System.out.println("enter a whole number plz");
        int num =input.nextInt();
        if ((num %2) ==0){
            System.out.println("even number");
        }
        else {
            System.out.println("odd number");
        }
    }
}
