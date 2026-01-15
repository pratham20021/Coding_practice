package OOPS.Abstraction;
//Abstraction using interface

import com.sun.tools.javac.Main;

interface payment{
    void pay();
}
class UPI implements payment{
    public void pay(){
        System.out.println("payment using the UPI");
    }
}

class Card implements payment{
    public void pay(){
        System.out.println("payment using the Card");
    }
}
public class Interface {
    public static void main(String[] args) {
         payment p1 = new UPI();
         payment p2 = new Card();
         p1.pay();
         p2.pay();
    }
}
