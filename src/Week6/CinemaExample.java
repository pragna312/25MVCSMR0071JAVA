package Week6;

abstract class okacinema {
    abstract void technology();
}

class avatar extends okacinema {
    @Override
    void technology() {
        System.out.println("I know avatar technology");
    }
}

public class CinemaExample {
    public static void main(String[] args) {
        okacinema obj = new avatar();
        obj.technology();
    }
}
