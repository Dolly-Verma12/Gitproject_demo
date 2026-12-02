package Search_Programs;

public class BinarySearch {
    public static void main(String[] args) {
    int[] arr={10,20,30,56};
    int key=2;
    int start=0;
    int end=arr.length-1;
   
    while(start<=end){
         int mid=start+(end-start)/2;
     if(key==arr[mid]){
        return ;
     }else if(key<arr[mid]){
        end=mid-1;
     }else {
        start=mid+1;
     }
    }
    System.out.println("Element not found!!!!");
}
}
