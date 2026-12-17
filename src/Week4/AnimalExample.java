package Week4;

class tiger{
    void eat(){
        System.out.println("Eating Simply");
    }
    void eat(String chicken){
        System.out.println("Eating :"+chicken);
    }
}

public class AnimalExample {
    public static void main(String[] args) {
        tiger obj=new tiger();
        obj.eat();
        obj.eat("chicken");
    }
}
