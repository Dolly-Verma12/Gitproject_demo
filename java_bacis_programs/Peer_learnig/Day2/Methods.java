package Peer_learnig.Day2;
class calculation{
    int multi(int a, int b){
    return a*b;
    }
}
public class Methods {
   public static void main(String[] args){
    calculation cl=new calculation();
    int val=cl.multi(12, 2);
    System.out.println(val);
   } 
}
