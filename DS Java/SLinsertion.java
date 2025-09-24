class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class SLinsertion{
    Node head;
    void createList(int n){
        for(int i=1;i<=n;i++){
            Node newNode=new Node(i*10);
            if(head==null){
                head=newNode;
            }
            else{
                Node temp;
                temp=head;
                while(temp.next!=null){
                    temp=temp.next;
                }
                temp.next=newNode;
            }

        }
    }
    void insertAtBeginning(int value){
        Node NewNode=new Node(value);
        NewNode.next=head;
        head=NewNode;
    }
    Node insertAtLast(int value){
        Node newone=new Node(value);
        if(head==null){
            head=newone;
        }
        Node last=head;
        while(last.next!=null){
            last=last.next;
        }
        last.next=newone;
        return head;
    }
    Node insertAfter(int data,int key){
        Node temp=head;
        Node newn = new Node(data);
        while(temp!=null){
            if(temp.data==key){
                break;
            }
            temp=temp.next;
        }
        if(temp==null){
            System.out.println("Key Not Found!!");
            return head;
        }
        newn.next=temp.next;
        temp.next=newn;
        return head;   
    }
    void Display(){
        Node temp=head;
        while(temp.next!=null){
             System.out.print(temp.data+"->");
             temp=temp.next;
        }
        System.out.println("Null");
    }
    public static void main(String[] args) {
        SLinsertion list=new SLinsertion();
        list.createList(6);
        System.out.println("OG List:");
        list.Display();
        list.insertAtBeginning(05);
        System.out.println("After Adding in Beginning:");
        list.Display();
        list.insertAtLast(60);
        System.out.println("After Adding in the End:");
        list.Display();
        list.insertAfter(45, 40);
        System.out.println("After Adding in Middle:");
        list.Display();
    }
    
}