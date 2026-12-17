package Week3;

class Employee {
    int id;

    Employee(int id) {
        this.id = id;
    }

    void callAnotherMethod(){
        this.callMethod();
    }

    Employee() {
        this(10);
    }

    void callMethod(){
        System.out.println("This Method is called.");
    }

    void act(Employee obj){
        System.out.println(obj.id);
    }

    void callingmethod(){
        act(this);
    }
}

public class ThisNotes {
    public static void main(String[] args) {
        Employee obj=new Employee();
        obj.callingmethod();
        obj.callAnotherMethod();
    }
}
