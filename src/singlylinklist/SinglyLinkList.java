
package singlylinklist;


public class SinglyLinkList {
    
    Node head;
    Node tail;
    int count=0;   
    
    public void addLast(int value) {
        Node newNode = new Node(value);
        
        if(head == null) {
            head = tail = newNode;
            return;
        }else {
            tail.next = newNode;
            tail = newNode;
        }
        
        count++;
        
        
    }
    
    public static void main(String[] args) {
        SinglyLinkList sll = new SinglyLinkList();
        sll.addLast(5);
        sll.addLast(10);
        sll.addLast(15);
        sll.addLast(20);
    }
    
    
}
