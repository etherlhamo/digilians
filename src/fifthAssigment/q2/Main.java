package fifthAssigment.q2;

public class Main {
    public static void main(String[] args) {
        Wallet wallet = new Wallet();
        System.out.println("Deposit 50: " + wallet.deposit(50));
        System.out.println("Withdraw 30: " + wallet.withdraw(30));
        System.out.println("Withdraw 200: " + wallet.withdraw(200));
        System.out.println("Deposit -10: " + wallet.deposit(-10));
        System.out.println("Withdraw 0: " + wallet.withdraw(0));
        System.out.println("Balance: " + wallet.getBalance() + " EGP");
    }
}