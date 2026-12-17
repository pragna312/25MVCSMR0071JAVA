package LabPrograms.StackHeapDemo02;

class Employee{
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    void display(){
        System.out.println("ID       :"+id);
        System.out.println("Name     :"+name);
        System.out.println("Salary   :"+salary);
        System.out.println("---------------------------------");
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {
        Employee e1=new Employee(101,"Pragna Sree Allu",200000);
        Employee e2=new Employee(102,"V.Aishwarya",400000);
        Employee e3=new Employee(103,"B.Indu",300000);
        e1.display();
        e2.display();
        e3.display();
    }
}
