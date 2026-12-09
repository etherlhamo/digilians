package secondassigment;
import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        // i will make the same program as q 1 but with a char
        Scanner user_input = new Scanner(System.in);
        System.out.println("plz enter your item price");
        char letter = user_input.next().charAt(0);
        System.out.println("your letter is  " + letter );
    }
}
// ---> why can't we make this whole thing in a single class