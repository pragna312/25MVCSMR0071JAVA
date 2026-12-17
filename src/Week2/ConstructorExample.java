package Week2;
//class baby{
//    String name;
//
//}
//public class ConstructorExample {
//    public static void main(String[] args) {
//        baby obj = new baby();
//        obj.name="Pragna";
//    }
//}


class baby{
    String name;
    baby(String name){
        this.name=name;
    }
}
public class ConstructorExample {
    public static void main(String[] args) {
        baby obj = new baby("Pragna");
        System.out.println("Baby name is "+obj.name);
    }
}

/*
Constructor

1.It is a special type of method(but not a method).
2.Has no return type.
3.Name should be same as class name.
4.It is used to initialize an object.
5.It is called when an object is created.
 */