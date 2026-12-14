package extrawork;
import java.util.Scanner;
public class q7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("plz enter the first num");
        int num1 = input.nextInt();
        input.nextLine();
        System.out.println("plz enter the second num");
        int num2 = input.nextInt();
        input.nextLine();
        System.out.println("plz choose an operator from (+,-,*,/)");
        String operator = input.next();
        switch (operator){
            case "+": System.out.println(num1 + "+" + num2 + " = " + (num1 + num2));

            case "-": System.out.println(num1 + "-" + num2 + " = " + (num1 - num2));

            case "/": System.out.println(num1 + "/" + num2 + " = " + (num1 / num2));

            case "*": System.out.println(num1 + "*" + num2 + " = " + (num1 * num2));
        }
    }
}
