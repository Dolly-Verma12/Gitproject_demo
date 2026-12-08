package collectionsPrograms;
import java.util.ArrayList;
import java.util.Iterator;
import  java.util.List;
public class ArrayListProgram {
    public static void main(String[] args){
        ArrayList<Integer> list=new ArrayList<>(100000);
        list.add(10);
        list.add(20);
        list.add(10);
        list.add(120);
        list.add(20);
     list.remove(10);
        // list.add(1,40);
        // System.out.println(list.get(0));
  
        // for(int i=0;i<list.size();i++){
        //     System.out.print(list.get(i)+" ");
        // }
      //  System.out.println(list.contains(5));
      List<Integer> li= List.of(1,2,3,4);
     list.addAll(li);
           System.out.println(list.size());
    //   list.remove(Integer.valueOf(10));
    // //  System.out.println(list);
    //   for(int i=0;i<list.size();i++){
    //         System.out.print(list.get(i)+" ");
    //     }
    // Iterator it=list.iterator();
    // while (it.hasNext()) {
    //     System.out.println(it.next());
    // }
       
    }
}
