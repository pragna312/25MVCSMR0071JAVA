package Week1;
class cricket{
    int overs;

    void batting(){
        System.out.println("Gill is Batting for "+overs+" overs.");
    }

    void bowling(){
        System.out.println("Bumrah is Bowling for "+overs+" overs.");
    }
}
public class CricketExample {
    public static void main(String[] args) {
        cricket obj=new cricket();
        obj.overs=4;
        obj.batting();
        obj.bowling();
    }
}
