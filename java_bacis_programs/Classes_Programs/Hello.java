package Classes_Programs;
import java.util.Scanner;


public class Hello {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String ns=sc.next();
        int n=sc.nextInt();
        System.out.println(ns+ n);
        System.out.println();
        System.out.println("Hello");
        String name="Dolly Verma";
        int age=21;
        System.out.println("Name: "+ name);
        System.out.println("Age "+ age);
         age=56;
          System.out.println("New Age "+ age);
         float fl=8.5f;
         System.out.println(fl);
      sc.close();
    }
}
