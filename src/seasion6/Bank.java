package seasion6;

public class Bank {
    String holdername;
    double balance;

    public Bank(String holdername,double balance){
        this.holdername = holdername;
        this.balance = balance;

    }
    public void deposite(double amount){
        balance += amount;
    }
    public  void  withdraw(double amount){
        balance -=amount;
    }

    public void showinfo(){
        System.out.println("Holder Name: " + holdername + "balance: " + balance);
    }
}
