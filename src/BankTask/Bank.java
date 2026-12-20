package BankTask;

public class Bank {double accountNumber;
    int accnumber;
    String Holder;
    double balance;



    public Bank(int aaccnumber,String Holder,double balance){
        this.accnumber=aaccnumber;
        this.Holder=Holder;
        this.balance=balance;

    }
    public void checkbalane(){
        System.out.println("you have " + balance + "$");
    }
    public void deposite(double money){
        balance+= money;
    }
    public void  witrhdraw(double money){

        if (balance<money){
            System.out.println("not enough funds");

        }   else balance-= money;
    }
}
