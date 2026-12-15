package Sessions5;
import java.util.Scanner;

public class method {
    public static void math(int num1,int num2,char sym){
        switch (sym){
            case '+':
                System.out.println("num1 + num2 = "+ (num1+num2) );
                break;
            case '-':
                System.out.println("num1 - num2 = "+ (num1-num2) );
                break;
            case '*':
                System.out.println("num1 * num2 = "+ (num1*num2) );
                break;
            case '/':
                if (num2==0){
                    System.out.println("cant divide by 0");
                }
                else System.out.println("num1 / num2 = "+ (num1/num2) );
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter +,-,/ or*");
        char sympol = input.nextLine().charAt(0);
        System.out.println("enter the first num");
        int num1 = input.nextInt();

        System.out.println("enter the second num");
        input.nextLine();
        int num2 = input.nextInt();
        math(num1,num2,sympol);
    }
}
