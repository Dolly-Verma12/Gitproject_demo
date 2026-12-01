import java.util.*;
public class StackProgram {
    public static void main(String[] args){
        // Stack <Integer> s=new Stack<>();
        // s.push(4);
        // System.out.println(s);
        Stack<Character>s=new Stack<>();
        String str="}]{]";
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch=='{'||ch=='['||ch=='('){
              s.push(ch);
            }else{
                if(s.isEmpty()){ 
                    System.out.println("false");
                    return;
                }  
                if(s.peek()=='('&&ch==')'){
                  s.pop();
                }
                else if(s.peek()=='{'&& ch=='}'){
                  s.pop();
                }
                else if( s.peek()=='['&&ch==']'){
                    s.pop();
                }
            else {
                System.out.println("false");return;
            }
        }
        }
        System.out.println(s.isEmpty());
        
    }
}
