package OOPS.Abstraction.Polymorphism;


class Animal{
    void sound(){
        System.out.println("Animal sound");
    }
}
class Dog extends Animal{
  void sound(){
      System.out.println("Dog Barks");
  }
}
class cat extends Animal{
    void sound(){
        System.out.println("Cat meow");
    }
}
public class Run_time {
    public static void main(String[] args) {
        Animal a1 = new Dog();
        Animal a2 = new cat();

        a1.sound();
        a2.sound();
    }
}
