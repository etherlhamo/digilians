package secondassigment;

import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        // i will make the same program as q 1 but with a double
        Scanner user_input = new Scanner(System.in);
        System.out.println("plz enter your item price");
        double price = user_input.nextDouble();
        System.out.println("your item price  " + price + "$");
    }
}
// i noticed that the scanner double method only accepts (.) not (,)