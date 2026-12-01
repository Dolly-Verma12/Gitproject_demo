class AStack{
int size=5;
int stack[]=new int[size];
int top=-1;
void push(int val){
if(top==size-1){
System.out.print("Stack overflow!!");
}else{ stack[++top]=val;
System.out.print("Enter value"+val);
}
}
void pop(){
if(top==-1){
System.out.print("Stack underflow");
}else{
System.out.print(stack[top--]+"pop");
}
}
}
public class ArrayStack{
public static void main(String[] args){
}
}
