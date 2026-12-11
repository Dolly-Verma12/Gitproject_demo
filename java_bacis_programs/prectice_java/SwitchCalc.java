package prectice_java;

import java.util.Scanner;
class cal{
    void add(int ...n){
     int sum=0;
     for(int a:n){
        sum=sum+a;
     }
     System.out.println("Addition: "+sum);
    }
      void mul(int ...n){
     int sum=1;
     for(int a:n){
        sum=sum*a;
     }
     System.out.println("Multiplication: "+sum);
    }
    void sub(int a,int b){
        int re=a-b;
        System.out.println("Subtraction: "+ re);
    }
    void div(double a,double b){
        try{
            double re=a/b;
            System.out.println("Division: "+re);
        }
        catch(ArithmeticException e){
            System.out.println("Number cannot divided by '0'");
        }
    }
}
public class SwitchCalc {
    public static void main(String[] args){
    Scanner s=new Scanner(System.in);
    cal c=new cal();
    System.out.println("Enter number 1(Add) \nEnter number 2(mul) \nEnter number 3(sub)\nEnter number 4(div)");
    int n=s.nextInt();
    switch (n) {
        case 1: c.add(2,3,4,5,6);break;
        case 2:c.mul(12,2,2,2);break;
        case 3:c.sub(4, 5);break;
        case 4:c.div(1, 2);break;
       
        default:System.out.println("invalid case");
            break;
    }
    s.close();
 
    }
    
}
