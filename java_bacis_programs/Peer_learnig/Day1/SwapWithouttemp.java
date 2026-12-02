package Peer_learnig.Day1;

import java.util.Scanner;

public class SwapWithouttemp {
    public static void main(String[] args){
   Scanner sc=new Scanner(System.in);
   int a=sc.nextInt();
   int b=sc.nextInt();
   int sum=a+b;
   System.out.println("Before Swap: "+a+" "+b);
   a=sum-a;
   b=sum-b;
   System.out.println("After Swap: "+a+" "+b);
sc.close();
}
}