package Intermediateops.filter.map;

import java.util.Arrays;
import java.util.List;
import java.util.stream.*;


public class EmpObjExample {
    public static void main(String[] args) {
        List<EmpObj> num = Arrays.asList(
                new EmpObj("Ram",50000),
                new EmpObj("Shyam",45000),
                new EmpObj("tin",33000),
                new EmpObj("joe",56000),
                new EmpObj("cook",67000));

        //extract the name using map
         List<String> empnames= num.stream()
                 .map(e->e.name)
                 .collect(Collectors.toList());
         System.out.println(empnames);

    }
}

class EmpObj {
    String name;
    int salary;
    public EmpObj(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }
}
