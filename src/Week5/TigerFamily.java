package Week5;

class Sherni{
    void eatingGame(){
        System.out.println("Sherni Won");
    }
}

class Cub extends Sherni{
    void eatingGame(){
        System.out.println("Cub Won");
    }
}

class Cub2 extends Cub{
    void eatingGame(){
        System.out.println("Cub2 Won");
    }
}

public class TigerFamily {
    public static void main(String[] args) {
        Sherni obj1=new Cub();
        Sherni obj2=new Cub2();
        obj1.eatingGame();
        obj2.eatingGame();
    }
}
