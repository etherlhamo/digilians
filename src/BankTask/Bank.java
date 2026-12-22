package BankTask;

public class Bank {
    private int  aaccnumber;
    private String Holder;
   private double balance;

    public Bank(int aaccnumber,String Holder,double balance){
        setaccnum(aaccnumber);
        setHolder(Holder);
        setBalance(balance);

    }
    public void  setaccnum(int aaccnumber){
        this.aaccnumber = aaccnumber;
    }
    public void  setHolder(String Holder){
        this.Holder = Holder;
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
    public void  witrhdraw(double balance, double money_out){

        if (this.balance< money_out){
            System.out.println("not enough funds");

        } else if (money_out <= 100000 && money_out >= balance &&  money_out > 0) {
            this.balance -= money_out;

        }
        else if(money_out <= 100000){
            System.out.println("cant withdraw this much");
        }
        else System.out.println("cant withdraw");


    }
    private void setBalance(double balance){
        if (balance <= 0) {

                System.out.println("balance cant be negative or 0");

        }
        else this.balance = balance;
}
}
