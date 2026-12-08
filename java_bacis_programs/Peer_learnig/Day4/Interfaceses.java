package Peer_learnig.Day4;
interface In1{
    void show();
} 
interface In2{
    void display();
}
  class child implements In1,In2{
   
   public  void show(){
  System.out.println("In1");
    }
  public  void display(){
        System.out.println("in2");
    }
}
 class Interfaceses {
     public static void main(String[] args){
  child ch=new child();
  ch.display();
  ch.show();
    }
}
