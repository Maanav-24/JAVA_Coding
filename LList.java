class Node{
    int data;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }
}
public class LList {
    Node head;
    void insertAtBegin(int data){
        Node newNode = new Node(data);
        if(head==null){
            head = newNode;
        }
        else{
            newNode.next = head;
            head = newNode;
        }
    }
    void insertAtLast(int data){
        Node temp = head;
        Node newNode = new Node(data);
        while(temp.next!=null){
            temp = temp.next;
        }
        temp.next = newNode;
    }
    void insertAtSpecificPos(int data, int pos){
        Node temp = head;
        Node newNode = new Node(data);
        for(int i=1;i<pos-1;i++){
            temp = temp.next;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }
    void display(){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
    public static void main(String [] args){
        LList list = new LList();
        list.insertAtBegin(5);
        list.insertAtLast(15);
        list.insertAtSpecificPos(10,2);
        list.display();
    }
}

