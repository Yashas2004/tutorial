//class Node{
//    int data;
//    Node next;
//    Node(int data){
//        this.data=data;
//        this.next=null;
//    }
//}
//class SLL {
//    Node head;
//    void insertAtHead(int val){
//        Node n= new Node(val);
//        n.next=head;
//        head=n;
//    }
//    int getSizeLL(){
//        int size=0;
//        Node temp=head;
//        while(temp!=null){
//            temp=temp.next;
//            size++;
//        }
//        return size;
//    }
//    void insertAtTail(int val) {
//        Node n = new Node(val);   // Create new node
//
//        if (head == null) {       // If list is empty
//            head = n;             // New node becomes head
//            return;
//        }
//
//        Node temp = head;         // Start from head
//        while (temp.next != null) { // Traverse until last node
//            temp = temp.next;
//        }
//
//        temp.next = n;            // Link last node to new node
//    }
//    void insertAtPos(int val, int pos) {
//        Node n = new Node(val);
//
//        // Case 1: Insert at head
//        if (pos == 1) {
//            n.next = head;
//            head = n;
//            return;
//        }
//
//        Node temp = head;
//        int count = 1;
//
//        // Traverse to the (pos-1)th node
//        while (temp != null && count < pos - 1) {
//            temp = temp.next;
//            count++;
//        }
//
//        // If position is out of bounds
//        if (temp == null) {
//            System.out.println("Position out of range");
//            return;
//        }
//
//        // Insert node at pos
//        n.next = temp.next;
//        temp.next = n;
//    }
//
//    void deleteAtHead(){
//        if (head==null){
//            System.out.println("LinkedList is Empty");
//            return;
//        }
//        Node toDelete=head;
//        head=head.next;
//        toDelete=null;
//    }
//    void deleteByValue(int val){
//        if (head==null)return;
//        if(head.data==val){
//            deleteAtHead();
//            return;
//        }
//        Node temp=head;
//        while(temp.next.data!=val && temp.next!=null){
//            temp=temp.next;
//        }
//        if(temp.next ==null ){
//            System.out.println("Value was not found to be deleted");
//            return;
//        }
//        Node todelete=temp.next;
//        temp.next=temp.next.next;
//        todelete=null;
//    }
//    void printLL(){
//        Node temp=head;
//        while(temp!=null){
//            System.out.print(temp.data+"->");
//            temp=temp.next;
//        }
//        System.out.println("NULL");
//    }
//}
//public class Main {
//    public static void main(String[] args) {
//        SLL sll = new SLL();
//        sll.insertAtHead(10);
//        sll.insertAtHead(20);
//        sll.insertAtHead(30);
//        sll.insertAtTail(2);
//        sll.insertAtHead(40);
//        sll.insertAtHead(50);
//        sll.insertAtTail(5);
//        sll.deleteByValue(30);
//        sll.printLL();
//        int sizeLL = sll.getSizeLL();
//    }
//}
