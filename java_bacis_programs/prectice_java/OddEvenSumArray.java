package prectice_java;

public class OddEvenSumArray {
    public static void main(String[] a){
        int []n={12,23,45,68,90};
        int sum=0;
        int even=0,odd=0;

        for(int i:n){
         sum+=i;
         if(i%2==0){
          even++;
         }else{
            odd++;
         }
        }
        System.out.println(sum+" "+even+" "+odd);
    }
}
