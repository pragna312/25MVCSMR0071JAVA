package Prgrms;

//Java Program to overload constructors
class student{
    int id;
    String name;
    int age;

    //Creating 1 arguments Constructor
    student(int i ){
        id = i;
    }

    //Creating 2 arguments Constructor
    student(int i, String n) {
        id = i;
        name = n;
    }

    //Creating 3 arguments Constructor
    student(int i, String n, int a) {
        id = i;
        name = n;
        age = a;
    }

    void display(){
        System.out.println(id+" "+name+" "+age);
    }
}
public class Constructor_Overloading {
    public static void main(String[] args) {
        student obj1=new student(101);
        student obj2=new student(102,"Pragna");
        student obj3=new student(103,"Aishwarya",19);
        obj1.display();
        obj2.display();
        obj3.display();
    }
}
