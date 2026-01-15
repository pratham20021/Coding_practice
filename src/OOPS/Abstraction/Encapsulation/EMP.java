package OOPS.Abstraction.Encapsulation;


class employee{
   private String name;
   private int age;
   private double salary;

    public String getName() {
        return name;
    }
    public void setName(String Name){
        this.name=Name;
    }
    public int getAge(){
        return age;
    }
    public void setAge(int Age){
        this.age=Age;
    }
    public Double getSalary(){
    return salary;
    }
    public void setSalary(Double Salary){
        if (salary>0){
            this.salary=Salary;
        }
    }
}
public class EMP {
    public static void main(String[] args) {
        employee emp=new employee();
         emp.setName("Pratham");
         emp.setAge(22);
         emp.setSalary(5500.90);

        System.out.println(emp.getName());
        System.out.println(emp.getAge());
        System.out.println(emp.getSalary());
    }
}
