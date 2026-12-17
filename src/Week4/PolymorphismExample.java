package Week4;

class Math {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class PolymorphismExample {
    public static void main(String[] args) {
        Math obj = new Math();
        System.out.println(obj.add(10, 20));
        System.out.println(obj.add(10, 20, 30));
    }
}
/*
Polymorphism - 2 types

CompileTime Polymorphism(method overloading)
Runtime Polymorphism (method overloading)
---------------------------------------
CompileTime Polymorphism(method overloading)
1)same class
2)method name should be same
3)return type should be same
4)no of parameters should be different
------------------------------------------
Runtime Polymorphism(method overloading)
1)multiple class
2)method name should be same
3)return type should be same
4)no of parameters should be same
 */
