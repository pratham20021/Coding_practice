package OOPS.Abstraction;

//Abstraction using abstract classes
abstract class Bank {
    abstract void getIntrestRate();

    void displayBank(){
        System.out.println("This is the bank");
    }
}

class SBI extends Bank {
    void getIntrestRate() {
        System.out.println("This is the SBI intrest  rate is 6%");
    }
}

class Hdfc extends Bank {
    void getIntrestRate() {
        System.out.println("This is the HDFC intrest rate is 8%");
    }
}

public class Abstraction{
    public static void main(String[] args) {
        Bank B1 = new SBI();
        Bank B2 = new Hdfc();
        B1.displayBank();
        B1.getIntrestRate();
        B2.displayBank();
        B2.getIntrestRate();
    }
}