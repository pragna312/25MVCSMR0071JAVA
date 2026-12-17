package Week4;

class student{
    int SId;
    String SName;

    /*void display(){
        System.out.println("Student ID : "+SId);
        System.out.println("Student Name : "+SName);
    }*/

    public int getSId() {
        return SId;
    }

    public void setSId(int SId) {
        if (SId>0){
            this.SId = SId;
        }

    }

    public String getSName() {
        return SName;
    }

    public void setSName(String SName) {
        this.SName = SName;
    }
}
public class EncapsulationExample {
    public static void main(String[] args) {
        student s1=new student();
        s1.setSId(101);
        s1.SName="Pragna";
        //s1.display();
    }

}
/*
Encapsulation

Binding dta and methods together in a single entity
(to protect data through methods)

keep variables private,
access variables through methods (which are public)
 */