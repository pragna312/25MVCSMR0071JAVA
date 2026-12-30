package Week7;

interface payment{
    void pay();
}

class upi implements payment{

    @Override
    public void pay() {
        System.out.println("UPI Payment");
    }
}

class cash implements payment{

    @Override
    public void pay() {
        System.out.println("Cash Payment");
    }
}

public class InterfaceExample2 {
    public static void main(String[] args) {
        payment obj1=new cash();
        payment obj2=new upi();
        obj1.pay();
        obj2.pay();
    }
}
