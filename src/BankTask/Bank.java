package BankTask;

public class Bank {
    int accnumber;
    String Holder;
   private double balance;



    public Bank(int aaccnumber,String Holder,double balance){
        this.accnumber=aaccnumber;
        this.Holder=Holder;
        setBalance(balance);

    }
    public double checkbalane(){
        return  this.balance;
    }
    public void deposite(double balance){
        if (balance >= 100000){
            System.out.println("cant depostie this much");
        } else if (balance<0) {
            System.out.println("cant deposite negative");
        }
        else this.balance += balance;
    }
    public void  witrhdraw(double balance){

        if (this.balance< balance){
            System.out.println("not enough funds");

        }   else this.balance-= balance;

    }
    public void setBalance(double balance){
        if (balance <= 0) {

                System.out.println("balance cant be negative or 0");

        }
        else this.balance = balance;
}
}
