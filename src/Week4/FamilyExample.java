package Week4;
 class grandparent{
     int height(){
         return 6;
     }
 }
 class parent1 extends grandparent{
     void display(){
         System.out.println("I am Parent");
     }
 }

 class child1 extends parent1{
     void engineering(){
         System.out.println("I am pursing B.Tech");
     }
 }
public class FamilyExample {
    public static void main(String[] args) {
        grandparent g = new grandparent();
        child1 c = new child1();
        parent1 p = new parent1();
        System.out.println(g.height());
        System.out.println(p.height());
        System.out.println(c.height());
        p.display();
        //c.display();
        c.engineering();
    }
}
