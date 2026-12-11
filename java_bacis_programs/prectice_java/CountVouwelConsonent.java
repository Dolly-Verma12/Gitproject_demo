package prectice_java;

public class CountVouwelConsonent {
    public static void main(String[] args){
        String str="kran^&abcde";
        int v=0,c=0;
        String st=str.toLowerCase();
        String st1=st.replaceAll("[^a-z]","");
        String comp="aeiou";
        for(int j=0;j<st1.length();j++){
           for(int i=0;i<comp.length();i++){
             if(st1.charAt(j)==comp.charAt(i)){
             v++;
             }
             
           }
        }
        System.out.println(v);
        System.out.println(st1.length()-v);
    }
}
