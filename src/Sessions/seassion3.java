package Sessions;
import java.util.Scanner;
public class seassion3 {
    public static void main(String[] args) {
//        String name1 = "helal";
//        String name2 = new String("helal");
//        String name3 = new String("helal");
//        //        System.out.println(age1.equals((name2))); //true
//        String name4 = "helal";
//        int age1 = 300;
//        int age2 = 300;
//
//        System.out.println();
//        System.out.println(age1 == age2); //true
//        System.out.println(name1 == name2); // false
//        System.out.println(name1 == name3); // false
//        System.out.println(name1 == name4); // true
//
//        System.out.println(1/0);

        // notes 1- wraper class threadclass  buffer for scanner java
        Scanner scanner = new Scanner(System.in);
        System.out.println("what is your name,age and favourite programming language and salary");
        String name = scanner.next();
        int age_per_year = scanner.nextInt();
        int age_per_month = age_per_year * 12;
        String langugage = scanner.next();
        double salary = scanner.nextDouble();
        System.out.println("Hello! your name is "+ name +  " your age is " + age_per_year + " which is " +age_per_month+ " months old" + " your favourite langugaeg is" + langugage + "your slaray is " + salary);
    }
}
