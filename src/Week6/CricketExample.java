package Week6;

abstract class vijay_shankar{
    abstract void helicopter_shot();
    void drive(){
        System.out.println("I know Drive");
    }
}

class dhoni extends vijay_shankar{

    @Override
    void helicopter_shot() {
        System.out.println("i know helicopter shot");
    }
}

public class CricketExample {
    public static void main(String[] args) {
        vijay_shankar obj=new dhoni();
        obj.helicopter_shot();
        obj.drive();
    }
}
