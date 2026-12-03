package java_bacis_programs.Peer_learnig.Day3;
 class BankP{
    void display(){
        System.out.println("Welcome to the bank ");
    }
 }
 class SBI extends BankP{
    
   void display(){
        System.out.println("This is SBI class");
    }
 }
public class Bank {
    public static void main(String[] args){
    BankP b=new SBI();
    b.display();
    }
}
