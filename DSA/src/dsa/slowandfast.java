package dsa;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class slowandfast{

    // Method to find middle element
    static Node findMiddle(Node head) {
        Node slow = head;
        Node fast = head;

        // Move slow by 1 step and fast by 2 steps
        while (fast != null && fast.next != null) {
            slow = slow.next;          // 1 step
            fast = fast.next.next;     // 2 steps
        }

        return slow;
    }

    public static void main(String[] args) {

        // Creating linked list
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(48);
        head.next.next.next.next = new Node(50);

        // Finding middle element
        Node middle = findMiddle(head);

        System.out.println("Middle Element: " + middle.data);
    }
}



