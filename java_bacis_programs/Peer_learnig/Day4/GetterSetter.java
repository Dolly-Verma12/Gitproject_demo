package Peer_learnig.Day4;
class Employee{
  private  String name;
   private String name2;
  private  int age;
  public void SetName(String n,String n2,int a){
    this.name=n;
    this.name2=n2;
    this.age=a;
  }
public void getName(){
    System.out.println("Name :"+name);
    System.out.println("Last Name  :"+name2);
    System.out.println("Age :"+age);
}

}
public class GetterSetter {
     public static void main(String[] args) {
    Employee emp=new Employee();
    emp.SetName("karn","verma",23);
    emp.getName();
  } 
}
