package Week7;

interface Flyable{
    void fly();
    default void eat(){
        System.out.println("I know how to eat.");
    }
}

class robo implements Flyable{

    @Override
    public void fly() {
        System.out.println("Robo can Fly.");
    }
}

class ostrich implements Flyable{

    @Override
    public void fly() {
        System.out.println("Ostrich can Fly.");
    }
}

public class InterfaceExample {
    public static void main(String[] args) {
        Flyable obj1=new robo();
        Flyable obj2=new ostrich();
        obj1.fly();
        obj2.fly();
    }
}

/*
concrete-Full implementation
abstract-no implementation
 */
