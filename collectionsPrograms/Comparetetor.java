package collectionsPrograms;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
class Student{
    String name;
    double gpa;
    Student(String n,double g){
        name=n;
        gpa=g;
    }
    String getName(){
    return name;
    }
    double getGp(){
        return gpa;
    }
}
public class Comparetetor {
    public static void main(String[] args){
//     String[] name={"karn","kajal","kiran","hlo"};
//     List <String> li=Arrays.asList(name);
//   //  li.sort(null);//increasing
//     li.sort((a,b)->b.length()-a.length());
//     System.out.println(li);
List<Student> li=new ArrayList<>();
li.add(new Student("krn",2.3));
li.add(new Student("krn",3.3));
li.add(new Student("krn",4.3));
li.add(new Student("krn",3.3));
li.sort((a,b)->{
    if(a.getGp()-b.getGp()>0){
        return 1;
    }else if(a.getGp()-b.getGp()<0){
        return -1;
    }else{
        return 0;
    }
});
for(Student s:li){
    System.out.println(s.getName()+":"+s.getGp());
}
    }
}
