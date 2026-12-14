package studysession;
import  java.util.Scanner;
public class DayChecker {

//    public static String checkDay(String day) {
//        return switch (day){
//            case "monday","thursday","Wednesday","Tuesday","friday" ->"normal";
//            case "saturday", "sunday" ->{int x = 1+2;
//            yield x + " weekend";}
//            case null, default -> "not a day";
//
//        };
//
//    }

    public static void main(String[] args) {
        System.out.println("enter the first letter of the day");
    Scanner user_input = new Scanner(System.in);
    char first_letter =user_input.nextLine().toUpperCase().charAt(0);
    switch (first_letter){
        case 'S':
            System.out.println("plz enter the second letter");
            char second_letter = user_input.nextLine().toUpperCase().charAt(0);
            if (first_letter=='S' && second_letter=='A'){
                System.out.println("the day is saturday");
            } else if (first_letter=='S' && second_letter=='U') {
                System.out.println("the day is sunday");
            }
            else System.out.println("invalid character");
            break;
        case 'M':
            System.out.println("the day is monday");
            break;
        case 't':
            System.out.println("plz enter the second letter");
             second_letter = user_input.nextLine().toUpperCase().charAt(0);
            if (first_letter=='T' && second_letter=='H'){
                System.out.println("the day is thursday");
            } else if (first_letter=='T' && second_letter=='U') {
                System.out.println("the day is tuesday");
            }
            else System.out.println("invalid character");
            break;
        case 'W':
            System.out.println("the day is wendday");
            break;
        case 'F':
            System.out.println("the day is friday");

    }




    }
}