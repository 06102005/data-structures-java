class Node{
    int data;
    Node next,prev;
    Node(int data){
        this.data=data;
        this.next=null;
        this.prev=null;
    }
}
public class DLdeletion{
    Node head=null;
    Node tail=null;
    void createList(int n){
        for(int i=1;i<=n;i++){
            Node newNode = new Node(i*10);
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
    void deleteAtBeginning(){
        Node temp=head;
        head=temp.next;
    }
    void deleteAtLast(){
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.prev.next=null;
    }
    Node deleteAfter(int key){
        Node temp=head;
        while(temp!=null){
            if(temp.data==key){
                break;
            }
            temp=temp.next;
        }
        if(temp==null||temp.next==null){
            return head;
        }
        Node del=temp.next;
        temp.next=del.next;
        if(del.next!=null){
            del.next.prev=temp;
        }
        return head;
    }
    void Display(){
        Node temp=head;
        while(temp.next!=null){
            System.out.print(temp.data+"<-->");
            temp=temp.next;
        }
        System.out.println("Null");
    }
    public static void main(String[] args) {
        DLdeletion list = new DLdeletion();
        list.createList(8);
        System.out.println("OG List :");
        list.Display();
        list.deleteAtBeginning();
        System.out.println("Deletion At Beginning :");
        list.Display();
        list.deleteAtLast();
        System.out.println("Deletion At Last :");
        list.Display();
        list.deleteAfter(40);
        System.out.println("Deletion After :");
        list.Display();
    }
}