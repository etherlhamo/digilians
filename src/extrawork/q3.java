package extrawork;
import java.util.Scanner;
public class q3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter your name plz");
        String name= input.nextLine();
        System.out.println("enter your age plz");
        int age = input.nextInt();
        int birth_year = (2026 -age);
        System.out.println("hello  "+name + " you were born in  " + birth_year );
    }
}
