package Week5;

class Prasad {
    void prize() {
        System.out.println("Prasad Won");
    }
}

class Pragna extends Prasad {
    void prize() {
        System.out.println("Pragna Won");
    }

    void lipstick() {
        System.out.println("Lakme Lipstick");
    }
}

public class RunTimeEx {
    public static void main(String[] args) {
        Prasad obj1 = new Prasad();
        Pragna obj2 = new Pragna();
        Prasad obj3 = new Pragna();
        obj3.prize();
        obj1.prize();
        obj2.prize();
        obj2.lipstick();
    }
}

/*
Prasad obj1    =     new Pragna();
reference            actual object

 */