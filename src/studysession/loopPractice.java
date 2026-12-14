package studysession;
import  java.util.Scanner;
public class loopPractice {
    public static void main(String[] args) {
 Scanner input = new Scanner(System.in);
        System.out.println("enter a number");
       int x= input.nextInt();

       int i = 1;
       int sum = 0;
       while (x!=i){
           sum +=i;
           i++;

       }
        System.out.println(sum);
    }
}
