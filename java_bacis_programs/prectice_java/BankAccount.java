package prectice_java;
class bank{
    private double amount;
    public void deposit(double n){
       this.amount+=n;
       System.out.println(amount);
    }
    public void withdrawal(double n){
        if(amount<n){
            System.out.println("Invalid amount");
            return;
        }
        amount-=n;
        System.out.println(amount);
    }
}
public class BankAccount {
    public static void main(String[] args){
        bank b=new bank();
        b.deposit(1223);
        b.withdrawal(1500);
    }
}
