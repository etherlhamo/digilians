package BankTask;

import java.util.Scanner;

public class Betterbank {
    static void main() {
        boolean finished = false;
        Scanner input = new Scanner(System.in);
        System.out.println("chose an acc number");
        int accnum = input.nextInt();
        input.nextLine();
        System.out.println("chose a name for the acc");
        String accname = input.nextLine();

        System.out.println("chose starting balance");
        double balance = input.nextInt();
        Bank ahmed = new Bank(accnum, accname, balance);


        while (!finished) {

            System.out.println("enter operation number 1 for withdraw 2 to deposit 3 to check balance");
            int choice = input.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("enter the amount of money to withdraw");
                    double money_out = input.nextDouble();
                    if (money_out > ahmed.checkbalane()) {
                        System.out.println("not enough funds");
                        break;
                    }
                    if (money_out < ahmed.checkbalane()) {
                        ahmed.witrhdraw(ahmed.checkbalane(),money_out);
                        System.out.println("you have " + ahmed.checkbalane() + " $");
                        System.out.println("type 1 to continue and 2 to finish");
                        int choice2 = input.nextInt();
                        if (choice2 == 1) {
                            continue;
                        } else if (choice2 == 2) {
                            finished = true;
                            System.out.println("have a nice day");
                            break;

                        } else {
                            System.out.println("wrong number");
                            continue;
                        }


                    }
                case 2:
                    System.out.println("enter the amount of money to deposite");

                    double money_in = input.nextDouble();
                    ahmed.deposite(money_in);
                    System.out.println(ahmed.checkbalane());
                    System.out.println("type 1 to continue and 2 to finish");
                    int choice2 = input.nextInt();
                    if (choice2 == 1) {
                        continue;
                    } else if (choice2 == 2) {
                        finished = true;
                        System.out.println("have a nice day");
                        break;

                    } else {
                        System.out.println("wrong number");
                        continue;
                    }
                case 3:
                    System.out.println(ahmed.checkbalane());
                    System.out.println("type 1 to continue and 2 to finish");
                    choice2 = input.nextInt();
                    if (choice2 == 1) {
                        continue;
                    } else if (choice2 == 2) {
                        finished = true;
                        System.out.println("have a nice day");
                        break;

                    } else {
                        System.out.println("wrong number");

                    }


            }
        }
    }
}
