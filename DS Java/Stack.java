
import java.util.Scanner;

class StackFun{
    int top;
    int[] stArray;
    int capacity;
    StackFun(int size){
        this.top=-1;
        this.capacity=size;
        stArray=new int[capacity];
    }
    void push(int value){
        if(top==capacity){
            System.out.println("Stack Overflow!!");
        }
        else{
            top++;
            stArray[top]=value;
            System.out.println("Item Pushed Successfully!!");
        }
    }
    void pop(){
        if(top==-1&&capacity==-1){
            System.out.println("Stack Underflow!!");
        }
        else{
            top=top-1;
            System.out.println("Item Popped Successfully!!");
        }
    }
    void peek(){
        if(top==-1){
            System.out.println("Stack is Empty!!");
        }
        else{
            System.out.println("Top Element is :"+stArray[top]);
        }
    }
    void display(){
        if(top==-1){
            System.out.println("Stack is Empty!!");
        }
        for (int i=top;i>=0;i--){
            if(i!=0){
             System.out.print(stArray[i]+"->");
            }
            else{
                System.out.println(stArray[i]);
            }
        }
        
    }
}
public class Stack{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the Stack:");
        int size = sc.nextInt();
        StackFun s = new StackFun(size);
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        s.pop();
        s.peek();
        s.display();

    }
}
