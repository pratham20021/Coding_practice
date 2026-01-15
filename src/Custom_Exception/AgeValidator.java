import Custom_Exception.InvalidAgeException;

import java.util.Scanner;

public static class AgeValidator{
           int age =0;
       Scanner sc = new Scanner(System.in);
      public void inputAge()throws InvalidAgeException
      {

          System.out.println("enter the age ");
          age = sc.nextInt();
          if(age<0)
          {
              throw new InvalidAgeException("Invalid Age");
          }

      }
}

public static void main(String[] args){
    AgeValidator ageValidator=new AgeValidator();
    try
        {
        ageValidator.inputAge();
        }
    catch(InvalidAgeException e)
        {
            System.out.println(e.getMessage());

        }
    finally {
        System.out.println("Good Bye");
    }
}