package oops.DataStructure.LinkedList;

class Node1 {
    int data;
    Node1 next;

    Node1(int data) {
        this.data = data;
        this.next = null;
    }
}

public class SLL {

    Node1 head;

    SLL() {
        head = null;
    }

    // Insert at Head
    void insertAtHead(int val) {
        Node1 n = new Node1(val);
        n.next = head;
        head = n;
    }

    // Insert at Tail
    void insertAtTail(int val) {
        Node1 n = new Node1(val);

        if (head == null) {
            head = n;
            return;
        }

        Node1 temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = n;
    }

    // Get Size
    int getLLSize() {
        int size = 0;
        Node1 temp = head;

        while (temp != null) {
            size++;
            temp = temp.next;
        }

        return size;
    }

    // Insert at Position
    void insertAtPos(int val, int pos) {
        int size = getLLSize();

        if (pos < 0 || pos > size) {
            System.out.println("Get lost");
            return;
        }

        if (pos == 0) {
            insertAtHead(val);
            return;
        }

        Node1 n = new Node1(val);
        Node1 temp = head;

        for (int i = 0; i < pos - 1; i++) {
            temp = temp.next;
        }

        n.next = temp.next;
        temp.next = n;
    }

    // Delete at Head
    void deleteAtHead() {
        if (head == null) {
            System.out.println("Linked list is empty");
            return;
        }

        head = head.next;
    }

    // Delete by Value
    void deleteByValue(int val) {
        if (head == null) {
            System.out.println("Linked list is empty");
            return;
        }

        if (head.data == val) {
            deleteAtHead();
            return;
        }

        Node1 temp = head;

        while (temp.next != null && temp.next.data != val) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Value not found");
            return;
        }

        temp.next = temp.next.next;
    }

    // Display
    void printSLL() {
        Node1 temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    // Main function
    public static void main(String[] args) {

        SLL sll = new SLL();

        sll.insertAtTail(45);
        sll.insertAtHead(10);
        sll.insertAtHead(20);
        sll.insertAtHead(30);

        System.out.println("Original Linked List:");
        sll.printSLL();

        sll.insertAtPos(500, 2);

        System.out.println("After inserting 500 at position 2:");
        sll.printSLL();

        sll.deleteAtHead();

        System.out.println("After deleting head:");
        sll.printSLL();

        sll.deleteByValue(45);

        System.out.println("After deleting 45:");
        sll.printSLL();

        System.out.println("Size: " + sll.getLLSize());
    }
}