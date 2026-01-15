package CodingChallange;
import java.util.*;
import java.util.stream.Collectors;

class crudemp{
    int id;
    String name;
    String dept;
    Double salary;
    crudemp(int id,String name,String dept,Double salary){
        this.id =id;
        this.name=name;
        this.dept=dept;
        this.salary=salary;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDept() {
        return dept;
    }
    public void setDept(String dept) {
        this.dept = dept;
    }
    public Double getSalary() {
        return salary;
    }
    public void setSalary(Double salary) {
        this.salary = salary;
    }
    public String toString() {
        return id + " " + name + " " + dept + " " + salary;
    }
}

class Main {
    public static void main(String[] args) {
        //create
        List<crudemp> emp = new ArrayList<>(Arrays.asList(
                new crudemp(101,"A","IT",30000.0),
                new crudemp(102,"B","HR",34000.0),
                new crudemp(103,"C","IT",65000.0),
                new crudemp(104,"D","HR",29000.0),
                new crudemp(105,"E","SALES",57000.0),
                new crudemp(106,"F","HR",62000.0)
        ));
        //read
        System.out.println("Employees list ");
        emp.forEach(System.out::println);
        //update
        emp.stream()
                .filter(e->e.getId()==102)
                .findFirst()
                .ifPresent(e->e.setSalary(55000.0));
        System.out.println("-----------------------------------------------------------");
        System.out.println("UPDATED Employees list ");
        emp.forEach(System.out::println);
        System.out.println("-----------------------------------------------------------");
       //DELETE
        emp.removeIf(e -> e.getId() == 104);
        System.out.println("-----------------------------------------------------------");
        System.out.println(" Deleted Employees list ");
        emp.forEach(System.out::println);
        System.out.println("-----------------------------------------------------------");
        //find count
        long count=emp.stream().count();
        System.out.println("\nTotal Employees: " + count);
        //employee whose how salary is greater than 5000
        System.out.println("\nEmployees with salary > 50000:");
        emp.stream()
                .filter(e->e.getSalary()>50000)
                .forEach(System.out::println);
        // group employee dept wise
        System.out.println("\ngrouped employee dept wise");
        Map<String, List<crudemp>> deptWise =
                emp.stream()
                        .collect(Collectors.groupingBy(crudemp::getDept));
        // Printing grouped employees
        deptWise.forEach((dept, empList) -> {
            System.out.println(dept);
            empList.forEach(System.out::println);
        });
    }
}
