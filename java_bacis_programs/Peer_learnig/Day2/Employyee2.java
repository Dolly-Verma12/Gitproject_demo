package Peer_learnig.Day2;
class emp{
    String name;
    double salary;
    void display(){
        System.out.println("Employee Name: "+name);
        System.out.println("Employee Salary: "+salary);
    }
}
public class Employyee2 {
   public static  void main(String[] args){
    emp E1=new emp();
    E1.name="karn";
    E1.salary=1000.00;
    E1.display();
   } 
}
