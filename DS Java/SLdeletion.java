class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class SLdeletion{
    Node head;
    void createList(int n){
        for(int i=1;i<=n;i++){
            Node newNode=new Node(i*10);
            if(head==null){
                head=newNode;
            }
            else{
                Node temp=head;
                while(temp.next!=null){
                    temp=temp.next;
                }
                temp.next=newNode;
        }
    }
 }
 void  deletionAtBeginning(){
    if(head==null){
       return ;
    }
    Node temp=head;
    head=temp.next;
 }
 Node deletionAtLast(){
    Node temp=head;
    while(temp.next.next!=null){
        temp=temp.next;
    } 
    temp.next=null;
    return head;
 }
 Node deletionAfter(int key){
    Node temp=head;
    Node prev=null;
    while(temp!=null&&temp.data!=key){
        prev=temp;
        temp=temp.next;
    }
    if(temp!=null){
        prev.next=temp.next;
    }
    else{
        System.out.println("Key Not Found!!");
    }
    return head;
    
 }
 void Display(){
    Node temp=head;
    while(temp!=null){
        System.out.print(temp.data+"-->");
        temp=temp.next;
    }
    System.out.println("Null");
 }
 public static void main(String[] args){
    SLdeletion list=new SLdeletion();
    list.createList(8);
    System.out.println("OG list:");
    list.Display();
    list.deletionAtBeginning();
    System.out.println("After deleting at Beginning :");
    list.Display();
    list.deletionAtLast();
    System.out.println("After deleting at the End :");
    list.Display();
    list.deletionAfter(40);
    System.out.println("After deleting at the Middle:");
    list.Display();
 }
}