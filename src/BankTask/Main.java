package BankTask;
import java.util.Scanner;
public class Main {
    static void main() {

        boolean finished = false;

            Bank ahmed = new Bank(1001,"ahmed",5000);
        System.out.println(ahmed.checkbalane());            Scanner input = new Scanner(System.in);
            System.out.println("enter the amount of money you wana add");
            double money_in = input.nextDouble();
            ahmed.deposite(money_in);
        System.out.println(ahmed.checkbalane());
            System.out.println("enter the amount of money you wana withdraw");
            double money_out = input.nextDouble();
            ahmed.witrhdraw(ahmed.checkbalane(), money_out);
        System.out.println(ahmed.checkbalane());


    }
}
