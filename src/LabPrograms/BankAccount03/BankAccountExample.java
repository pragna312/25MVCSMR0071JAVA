package LabPrograms.BankAccount03;

class BankAccount {
    private double balance;

    //Setter method
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Invalid balance" );
        }
    }

    //Getter Method
    public double getBalance() {
        return balance;
    }
}

public class BankAccountExample {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount();

        //Setting Valid balance
        b1.setBalance(50000);
        System.out.println("Balance : "+b1.getBalance());

        //Trying to set negative balance
        b1.setBalance(-20000);
        System.out.println("Balance : "+b1.getBalance());

        //Direct access not allowed
        //b1.balance=-50000; //compliation error
    }
}
 