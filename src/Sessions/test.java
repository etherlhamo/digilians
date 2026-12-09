package Sessions;

import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter your full name ");
        String fullname =input.nextLine();
        System.out.println("your name is " + fullname);
        int age =input.nextInt();
        System.out.println("enter your age ");
        System.out.println("your age is " + age);
        double salary =input.nextDouble();
        System.out.println("enter your salary ");
        System.out.println("your salary is " + salary);

//        System.out.println("your name is  " + fullname + " your age is " + age + " your salary is " + salary );


    }
}
