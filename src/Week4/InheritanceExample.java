package Week4;

class parent{
    int height(){
       return 6;
    }
}
class child extends parent{
    int height(){
        return 7;
    }

}
public class InheritanceExample {
    public static void main(String[] args) {
        child obj=new child();
        System.out.println(obj.height());
    }
}
/*
Inheritance

Acquiring properties from one class to another class.

There are total 5 type
1)Single
2)Multi Level
3)Hierarchical
4)Multiple
5)Hybrid

Java doesn't support multiple and hybrid
 */