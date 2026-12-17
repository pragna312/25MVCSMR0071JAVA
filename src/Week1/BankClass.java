package Week1;
class bank{
    int amount;
    void deposit(int a){
        this.amount=a;
    }
    void withdraw(int b){
        if (this.amount>b) {
            this.amount = this.amount - b;
        }else{
            System.out.println("Insufficient Balance");
        }
    }
    void checkBalance(){
        System.out.println(this.amount);
    }
}
public class BankClass {
    public static void main(String[] args) {
        bank obj =new bank();
        obj.deposit(10000);
        obj.checkBalance();
        obj.withdraw(5000);
        obj.checkBalance();
    }
}
