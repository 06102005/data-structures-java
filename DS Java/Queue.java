
import java.util.Scanner;

class QueueFun{
    int front;
    int rear;
    int capacity;
    int size;
    int[] quArray;
    QueueFun(int Tsize){
        this.front=-1;
        this.rear=-1;
        this.capacity=Tsize;
        quArray = new int[capacity];
    }
    void enqueue(int value){
        if(front==capacity-1&&rear==capacity-1){
            System.out.println("Queue Overflow!!");
        }
        else if(front==-1&&rear==-1){
            System.out.println("Queue is Empty!!");
            front=0;
            rear=0;
            quArray[rear]=value;
        }
        else{
            rear++;
            quArray[rear]=value;
        }
    }
    void dequeue(){
        if(front==-1&&rear==-1){
            System.out.println("Queue Underflow!!");
        }
        else if(front==rear){
            System.out.println("Queue is Empty!!");
            front=rear=-1;
        }
        else{
            front++;
        }
    }
    void display(){
        for(int i=front;i<=rear;i++){
            System.out.print(quArray[i]+"->");
        }
        System.out.println();
    }
}
public class Queue{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the Queue:");
        int size = sc.nextInt();
        QueueFun q = new QueueFun(size);
        q.enqueue(11);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        System.out.println("Queue:");
        q.display();
        q.dequeue();
        System.out.println("Queue after Dequeue function:");
        q.display();
    }
}