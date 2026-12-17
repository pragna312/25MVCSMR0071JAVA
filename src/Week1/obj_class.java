package Week1;

class student{
    int roll_no=71;
    int age=19;
    void study(){
        System.out.println("Student is studying");
    }
    void display(){
        System.out.println("Student age is "+age);
        System.out.println("Student roll number is "+roll_no);
    }
}
public class obj_class {
    public static void main(String[] args) {
        student obj=new student();
        obj.display();
        obj.study();
    }
}
