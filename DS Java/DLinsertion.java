class Node{
    int data;
    Node next,prev;
    Node(int data){
        this.data=data;
        this.next=null;
        this.prev=null;
    }
}
public class DLinsertion{
    Node head=null;
    Node tail=null;
    void createList(int n){
        for(int i=1;i<=n;i++){
            Node newNode=new Node(i*10);
            if(head==null){
                head=tail=newNode;
            }
            else{
                    tail.next=newNode;
                    newNode.prev=tail;
                    tail=newNode;
                }
            }

        }
    void insertAtBeginning(int value){
        Node newNode = new Node(value);
        if(head==null){
            head=newNode;
        }
        else{
            newNode.next=head;
            head.prev=newNode;
            head=newNode;
        }
    }
    void insertAtLast(int value){
        Node newNode = new Node(value);
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newNode;
    }
    Node insertAfter(int data,int key){
        Node newNode = new Node(data);
        Node temp=head;
        while(temp!=null){
            if(temp.data==key){
                break;
            }
            temp=temp.next;
        }
        if(temp==null){
            return head;
        }
        newNode.next=temp.next;
        temp.next=newNode;
        newNode.prev=temp;
        if(temp.next!=null){
            newNode.next.prev=newNode;
        }
        return head;
    }
    void Display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"<-->");
            temp=temp.next;
        }
        System.out.println("null");
    }
    public static void main(String[] args){
        DLinsertion list = new DLinsertion();
        list.createList(6);
        System.out.println("OG List :");
        list.Display();
        list.insertAtBeginning(5);
        System.out.println("After Adding at Beginning :");
        list.Display();
        list.insertAtLast(70);
        System.out.println("After Adding at the End :");
        list.Display();
        list.insertAfter(45,40);
        System.out.println("After Adding in the Middle :");
        list.Display();
    }
}