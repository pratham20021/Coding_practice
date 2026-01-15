package Intermediateops.filter;

// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;
import java.util.stream.*;
class AgeFilter {
    public static void main(String[] args) {
        List<Employee> Empdata = Arrays.asList(
                new Employee("ram",24),
                new Employee("shyam",33),
                new Employee("tim",55),
                new Employee("joe",26),
                new Employee("alle",37));

        System.out.println(Empdata);

        List<Employee> agefilter = Empdata.stream()
                .filter(e->e.age>35)
                .collect(Collectors.toList());
        System.out.println(agefilter);
    }
}

class Employee{
    String name;
    int age;

    Employee(String name,int age){
        this.name=name;
        this.age=age;
    }
    @Override
    public String toString() {
        return "(" + name + "," + age + ")";
    }
}
