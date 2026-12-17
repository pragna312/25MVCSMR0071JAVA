package Week1;

class ChatBandar{
    int panipuri;
    int cutlet;

    void panipurimaking(){
        System.out.println(panipuri);
    }
    void cutletmaking(){
        System.out.println(cutlet);
    }

}
public class PaniPuri_Example {
    public static void main(String[] args) {
        ChatBandar obj=new ChatBandar();
        obj.panipuri=6;
        obj.cutlet=4;
        obj.panipurimaking();
        obj.cutletmaking();
    }
}
