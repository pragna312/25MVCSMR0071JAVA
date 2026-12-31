package LabPrograms.AbstractEmployee05;

abstract class Employee{
    abstract void display();
}

interface Payable{
    void salary();
}

class Manager extends Employee implements Payable{

    public void display(){
        System.out.println("Manager Employee");
    }

    public void salary(){
        System.out.println("Manager Salary :20000");
    }
}

class Developer extends Employee implements Payable{
    public void display() {
            System.out.println("Developer Employee");
    }

    public void salary(){
        System.out.println("Developer Salary :40000");
    }
}
public class Main {
    public static void main(String[] args) {
        Payable p;
        p=new Manager();
        p.salary();
        p=new Developer();
        p.salary();
    }
}
