package Week4;
class GoogleAccount{
    int id;
    String password;

    public GoogleAccount(int id, String password) {
        this.id = id;
        this.password = password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getId() {
        return id;
    }
}
public class GoogleExample {
    public static void main(String[] args) {
        GoogleAccount acc1=new GoogleAccount(101,"Pragna@123");
        acc1.setPassword("Prasad@123");
        acc1.getId();
    }
}
