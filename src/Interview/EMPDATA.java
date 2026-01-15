package Interview;

import java.util.*;
import java.util.stream.*;

class Employee{
    int id;
    String name;
    String dept;
    Double salary;

    Employee( int id,String name,String dept,Double salary){
        this.id=id;
        this.name=name;
        this.dept=dept;
        this.salary=salary;
    }
}

public class EMPDATA{
    public static void main(String[] args){
        List<Employee> employees = Arrays.asList(
                new Employee(1,"ram","IT",51000.0),
                new Employee(2,"prem","Finance",43000.0),
                new Employee(3,"kum","HR",45000.0),
                new Employee(4,"chim","IT",55000.0),
                new Employee(5,"tom","HR",61000.0),
                new Employee(6,"aun","Finance",39000.0));

        //Finding the average salary by department
        Map<String,Double> avgSalaryDept =
                employees.stream()
                        .collect(Collectors.groupingBy(e->e.dept,Collectors
                                .averagingDouble(e->e.salary)));

        avgSalaryDept.forEach((k, v) ->
                System.out.println(k + " : " + v)
        );
        System.out.println("----------------------------");

        //Find employee with the highest salary
        Employee HighestSalary =
                employees.stream()
                        .max(Comparator.comparingDouble(e->e.salary))
                        .orElse(null);
        System.out.println(HighestSalary.name+":"+HighestSalary.salary);
        System.out.println("----------------------------");


        //Filter employee whose salary is greater than 50,000

        List<Employee> SalaryGreater =
                employees.stream()
                        .filter(e->e.salary>50000)
                        .collect(Collectors.toList());

        SalaryGreater.forEach(e ->
                System.out.println(e.name + " : " + e.salary)
        );
    }
}






