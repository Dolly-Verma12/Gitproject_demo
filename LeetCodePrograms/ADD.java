public class ADD {
    public static void main(String[] args){
        String[] ar={"++X","X++","--X"};
        int X=0;
        for(int i=0;i<ar.length;i++){
            if(ar[i]=="++X"||ar[i]=="X++"){
                X=X+1;

            }else if(ar[i]=="--X"||ar[i]=="X--"){
                   X=X-1;
            }
                
            
        }System.out.println(X);
    }
}
