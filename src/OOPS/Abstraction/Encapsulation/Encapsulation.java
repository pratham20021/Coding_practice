package OOPS.Abstraction.Encapsulation;


class BankBalance{
    private double Balance;

    public void deposit(double amount){
        Balance = Balance + amount;
    }

    public void withdraw(double amount){
        Balance = Balance - amount;
    }

    public double getBalance(){
        return Balance;
    }
}
public class Encapsulation {
    public static void main(String[] args) {
        BankBalance balance = new BankBalance();
        balance.deposit(1000);
        balance.withdraw(100);

        System.out.println(balance.getBalance());
    }
}
