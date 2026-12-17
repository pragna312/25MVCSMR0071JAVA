package Week2;
class student{
    String name;
    int id;

    public student(String name, int id) {
        this.name = name;
        this.id = id;
        System.out.println("Student name is "+this.name+" and Roll number is "+this.id+".");
    }
}


public class StudentEx {
    public static void main(String[] args) {
        student obj=new student("Pragna Sree Allu",71);
    }
}
