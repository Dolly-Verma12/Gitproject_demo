package collectionsPrograms;

import java.util.ArrayList;
import java.util.Collection;

class Student {
    String name;
    int age;
    Student(String n,int a){
        name=n;
        age=a;
    }
    void display(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
    }
}
public class Program1 {
    public static void main(String[] args){
    Student s1=new Student("karn", 12);
    Student s2=new Student("Mai", 17);

    Collection <Student> stu=new ArrayList<>();
    stu.add(s1);
    stu.add(s2);
    for(Student s: stu){
        s.display();
        System.out.println("_________________");
    }
    }
}
