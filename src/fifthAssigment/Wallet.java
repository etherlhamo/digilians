package fifthAssigment;

public class Wallet {
//
    private  int balance=100 ;

public boolean Withdraw(int amount){
    if (amount>0 && amount < this.balance){
        balance -= amount;
        return true;
    }
    else return false;
}
public boolean Deposit(int amount){
    if (amount>0){
        balance+= amount;
        return true;
    }
    else return false;
}

public  void  getbalance(){
    System.out.println(balance + " EGP");
}
}

