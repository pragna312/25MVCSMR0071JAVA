package Week4;

class mother{
    int height(){
        return 5;
    }
}
class sister extends mother{
    void display(){
        System.out.println("I am Sister of Shashank.");
        System.out.println("I am Daughter of Sudha");
    }

}
class brother extends mother{
    int height(){
        return 6;
    }
    void display(){
        System.out.println("I am Brother of Pragna.");
        System.out.println("I am Son of Sudha");
    }

}
public class HierarchyExample {
    public static void main(String[] args) {
        mother obj1=new mother();
        sister obj2=new sister();
        brother obj3=new brother();
        System.out.println("Mother Height : "+obj1.height());
        System.out.println("Sister Height : "+obj2.height());
        obj2.display();
        System.out.println("Brother Height : "+obj3.height());
        obj3.display();
    }
}
