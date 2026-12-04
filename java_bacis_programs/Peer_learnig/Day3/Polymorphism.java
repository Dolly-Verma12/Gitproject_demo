package Peer_learnig.Day3;
// class student {
//     void display(String N){
//         System.out.println("Name: "+N);
//     }
//     void display(String N,int num){
//        System.out.println("Name: "+N);
//        System.out.println("num: "+num);
//     }
//        void display(String N,int num,int marks){
//        System.out.println("Name: "+N);
//        System.out.println("num: "+num);
//        System.out.println("Marks: "+marks);
//     }
// }
class Animal{
    void sound(){
        System.out.println("p sound");
    }
}
class Dog extends Animal{
    void sound(){
        System.out.println("Dog bark");
    }
}
public class Polymorphism {
    public static void main(String[] args){
    // student s=new student();
    // s.display("karan");
    // s.display("karan",45);
    // s.display("karan",434534,56);
    Animal a=new Dog();
    a.sound();
    }
}
