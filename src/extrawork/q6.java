package extrawork;
import  java.util.Scanner;
public class q6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("plz enter a whole number");
        int num = input.nextInt();
        if(num > 0) {
            System.out.println("positive num");
        } else if (num == 0) {
            System.out.println("the num is 0");
        } else if (num < 0) {
            System.out.println("negative num");


        }
    }
}



// i think we can solve this also with modern switch statment --->
// lile this
 //return switch (num){
//            case ,"friday" ->"normal";
//            case "saturday", "sunday" ->{int x = 1+2;
//            yield x + " weekend";}
//            case null, default -> "not a day";
//
//        };