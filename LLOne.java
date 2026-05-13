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
        if(head == null){
            Node node = new Node(val,null);
            head = node;
            tail = node;
            return;
        }
        Node node = new Node(val,null);
        tail.next = node;
        tail = node;
        //Node node = new Node(val);
    }

    public void traverse(){
        Node temp = head;
        while(temp!=null){
            System.out.println(temp.val);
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
    }
}