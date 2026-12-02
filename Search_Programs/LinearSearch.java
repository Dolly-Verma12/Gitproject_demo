package Search_Programs;

public class LinearSearch {
    public static void main(String[] args){
        int [] arr={10,50,70,80};
        int key=70;
        int index=-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==key){
                index=i;
            }
        }
        if(index==-1){
            System.out.println("Element not found!!");return ;
        }else{
            System.out.println("Element found in index= "+index);
        }
    }
}
