import java.util.Stack;
public class Demo{
public static void main(String[] args){
Stack<String> st=new Stack<>();
st.push("A");
st.push("B");
st.push("C");
st.push("D");
System.out.print(st);
System.out.print("Stack peek" + st.peek());
}}