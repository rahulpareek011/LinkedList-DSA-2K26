class Node{
    int val;
    Node next;

    Node(int val,Node next){
        this.val = val;
        this.next = next;
    }
}

class RahulLinkedList{
    Node head = null;
    Node tail = null;
    
    public void add(int val){
        Node node = new Node(val,null);
        if(head == null){
            head = node;
            tail = node;
            System.out.println(head==tail);
            return;
        }
        tail.next = node;
        tail = node;
        //Node node = new Node(val);
    }

    public void traverse(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.val+" ->"+" ");
            temp = temp.next;
        }
        System.out.print("null");
    }

    public void insertFirst(int val){
        Node node = new Node(val,null);
        if(head==null){
            head = node;
            tail = node;
            return;
        }
        node.next = head;
        head = node;
    }

    public void insertAtSpecificPos(int val, int pos){
        Node node = new Node(val,null);
        Node temp = head;
        int count = 0;
        while(temp!=null){
            count++;
            if(count==pos-1){
                node.next = temp.next;
                temp.next = node;
                return;
            }
            temp = temp.next;
        }
    }

    public void deleteLast(){
        Node temp = head;
        while(temp.next!=tail){
            temp = temp.next;
        }
        //System.out.println(temp.next+"!="+tail); will be same
        temp.next = null;
        tail = temp;
    }

    public void deleteFirst(){
        //head = head.next; this single also deleting but why i'm feeling like the old head next have new head object so i'll  be doing
        Node temp = head.next;
        head.next = null;
        head = temp;
    }

    public void deleteSpecificPos(int pos){
        Node temp = head;
        int count = 0;
        while(temp!=null){
            count++;
            if(count==pos-1){
                //temp.next = temp.next.next; alone capable, but same above feeling
                Node tempN = temp.next.next;
                temp.next.next = null;
                temp.next = tempN;
            }
            temp = temp.next;
        }
    }
}

public class LLOne{
    public static void main(String[] args) {
        RahulLinkedList rll = new RahulLinkedList();
        rll.add(10);
        rll.add(20);
        rll.add(30);
        rll.traverse();

        System.out.println();
        
        System.out.println("inserting 5 in first");
        rll.insertFirst(5);
        rll.traverse();

        System.out.println();

        System.out.println("inserting in specific position");
        rll.insertAtSpecificPos(15, 3);//inserting 15 at 3rd position
        rll.traverse();

        System.out.println();

        System.out.println("Deleting the last node");
        rll.deleteLast();
        rll.traverse();
        
        System.out.println();

        System.out.println("Deleting the First node");
        rll.deleteFirst();
        rll.traverse();
        
        System.out.println();

        rll.add(25);
        rll.add(30);
        rll.traverse();

        System.out.println();

        System.out.println("Deleting the Specific node");
        rll.deleteSpecificPos(4);
        rll.traverse();
    }
}