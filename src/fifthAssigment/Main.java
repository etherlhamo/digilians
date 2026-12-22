package fifthAssigment;

public class Main {
    static void main() {

        MovieTicket film1 = new MovieTicket("Adventure",100,3);
        MovieTicket film2 = new MovieTicket("Comedy",80,2);
        film1.displayInfo();
        film2.displayInfo();

        // end of q1
        //_______________________________________________//
        Wallet obj1 = new Wallet();
        System.out.println(obj1.Deposit(50));
        System.out.println(obj1.Withdraw(30));
        System.out.println(obj1.Withdraw(200));
        System.out.println(obj1.Deposit(-10));
        System.out.println(obj1.Withdraw(0));
        obj1.getbalance();
//       end of q2
//        ------------------------------------------------------------//

        Car car = new Car("Toyota",4);
        Bicycle bicycle = new Bicycle("Giant",7);
        car.displayInfo();
        bicycle.displayInfo();








    }
}
