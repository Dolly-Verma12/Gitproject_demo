package java_bacis_programs.Peer_learnig.Day3;
class Shape{
   void display(){
    System.out.println("parant classs");
    }
}
class Circle extends Shape{
    int r;
    Circle(int r){
        this.r=r;
    }
    void display( ){
        System.out.println("Circle Area: "+3.14*r*r);
    }
}
class Rectangle extends Shape{
    int l,b;
    Rectangle(int l,int b){
        this.l=l;
        this.b=b;
    }
    void display(int l,int b){
        System.out.println("Rectengle Area: "+l*b);
    }
}
public class MultipleInheritance {
    public static void main(String[] args){
    Shape s=new Circle(23);
    Shape s2=new Rectangle(23,12);
    s2.display();
    s.display();
    }
}
