package fifthAssigment;
public class Main {
    public static void main(String[] args) {

        MovieTicket film1 = new MovieTicket("Adventure", 100, 3);
        MovieTicket film2 = new MovieTicket("Comedy", 80, 2);
        film1.displayInfo();
        film2.displayInfo();
        //end of q1
        //----------------------------------------------------------------//



        Wallet wallet = new Wallet();
        System.out.println("Deposit 50: " + wallet.deposit(50));
        System.out.println("Withdraw 30: " + wallet.withdraw(30));
        System.out.println("Withdraw 200: " + wallet.withdraw(200));
        System.out.println("Deposit -10: " + wallet.deposit(-10));
        System.out.println("Withdraw 0: " + wallet.withdraw(0));
        System.out.println("Balance: " + wallet.getBalance() + " EGP");

        // end of q2
        //-------------------------------------------------



        Car car = new Car("Toyota", 4);
        Bicycle bicycle = new Bicycle("Giant", 7);
        car.displayInfo();
        bicycle.displayInfo();





    }
}