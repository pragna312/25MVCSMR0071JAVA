package Week4;

class Father{
    int asset(){
        return 500000;
    }
}

class Pragna extends Father{
    int asset(){
        return 200000;
    }
}
public class AssetExample {
    public static void main(String[] args) {
        Father obj1=new Father();
        Pragna obj=new Pragna();
        System.out.println(obj1.asset());
        System.out.println(obj.asset());
    }
}
