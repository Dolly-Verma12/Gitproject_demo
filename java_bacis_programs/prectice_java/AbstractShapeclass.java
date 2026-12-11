package prectice_java;
abstract class Shape1{
    abstract void area();
} 
class Rect extends Shape1{
    int l,b;
    Rect(int l,int b ){
        this.l=l;
        this.b=b;
    }
 void area(){
    System.out.println("Area "+(l*b));
 }
} 
class Cir extends Shape1{
    int r;
    Cir(int r){
        this.r=r;
    }
    void area(){
        System.out.println("Area ci"+(2*3.14*r));
    }
}
public class AbstractShapeclass {
    public static void main(String[] a){
        Shape1 s=new Rect(2 ,3);
        s.area();
    }
}
