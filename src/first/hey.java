package first;
import  java.util.Scanner;
public class hey {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
        System.out.println("what is your name,age and favourite programming language?");
        String name = scanner.next();
        int age_per_year = scanner.nextInt();
        int age_per_month = age_per_year * 12;
        String langugage = scanner.next();
        System.out.println("Hello! My name is Mohamed i am " + age_per_year);
    }
}
