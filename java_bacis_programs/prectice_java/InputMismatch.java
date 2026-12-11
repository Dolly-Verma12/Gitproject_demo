package prectice_java;

import java.util.InputMismatchException;
import java.util.Scanner;

public class InputMismatch {
    public static void main(String[] ar){
        Scanner s=new Scanner(System.in);
        try{
        int a=s.nextInt();
        int b=s.nextInt();
        int re=a/b;
        System.out.println(re);
        } catch(InputMismatchException e){
            System.out.println("Input mismatch!!");
        }catch(ArithmeticException e){
            System.out.println("arithmetic");
        }finally{
            System.out.println("Completion");
        }
s.close();
    }
}
