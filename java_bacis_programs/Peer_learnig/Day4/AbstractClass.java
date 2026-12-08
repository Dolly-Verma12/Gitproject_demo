package Peer_learnig.Day4;
abstract class Parant{
    abstract void display();
    
}
class child extends Parant{
    void display(){
System.out.println("child!!");
    }
}
class child1 extends Parant{
    void display(){
System.out.println("child1!!");
    }
}
public class AbstractClass {
    public static void main(String[] args){
child ch=new child();
ch.display(); 
    }
}
