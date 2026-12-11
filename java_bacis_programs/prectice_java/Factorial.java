package prectice_java;
class fact{
    int calculate(int n){
        if(n==0){
            return 1;
        }
        return n*calculate(n-1);
    }
}
public class Factorial {
   public static void main(String[] args){
    fact f=new fact();
System.out.print(f.calculate(5));
   } 
}
