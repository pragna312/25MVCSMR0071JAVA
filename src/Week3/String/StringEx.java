package Week3.String;

public class StringEx {
    public static void main(String[] args) {
        String s="Pragna";
        String a=new String("Pragna");
        System.out.println(s==a);
        System.out.println(s.equals(a));

        String s2="Hi";
        String b="Hi";
        System.out.println(s2==b);
        System.out.println(s2.equals(b));

        String c=new String("Pragna");
        System.out.println(c==a);
        System.out.println(c.equals(a));

        String s1="Pragna";
        s1=s1.concat(" Sree");
        System.out.println(s1);
    }
}
/*
 String is immutable it creates new object.
 2 ways to create object.

 1)string literal
 2)new keyword

 == checks address preference
 equals checks content value
* ==
*/