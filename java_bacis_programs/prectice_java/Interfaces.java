package prectice_java;

interface Printable{
     void show();
       
}
interface Scannable{
    void show1();
}
class R implements Printable,Scannable{
public void show(){
    System.out.println("hlooo");
}
 public void show1(){
System.out.println("helloo2");
}
}
public class Interfaces {
  public static void main(String[] a){
    R p=new R();
    p.show();
    p.show1();
  }  
}
