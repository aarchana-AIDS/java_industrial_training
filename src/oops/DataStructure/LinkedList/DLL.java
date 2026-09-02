package oops.DataStructure.LinkedList;

class Node {
    int data;
    Node prev;
    Node next;

    Node(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

public class DLL {
    Node head;

    DLL() {
        head = null;
    }

    void insertAtHead(int val) {
        Node n = new Node(val);

        if (head != null) {
            n.next = head;
            head.prev = n;
        }

        head = n;
    }

    void insertAtTail(int val) {
        Node n = new Node(val);

        if (head == null) {
            head = n;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = n;
        n.prev = temp;
    }

    int getSize() {
        int size = 0;
        Node temp = head;

        while (temp != null) {
            size++;
            temp = temp.next;
        }

        return size;
    }

    void insertAtPos(int val, int pos) {
        int size = getSize();

        if (pos < 0 || pos > size) {
            System.out.println("Invalid position");
            return;
        }

        if (pos == 0) {
            insertAtHead(val);
            return;
        }

        if (pos == size) {
            insertAtTail(val);
            return;
        }

        Node n = new Node(val);
        Node temp = head;

        for (int i = 0; i < pos - 1; i++) {
            temp = temp.next;
        }

        n.next = temp.next;
        n.prev = temp;

        temp.next.prev = n;
        temp.next = n;
    }

    void deleteAtHead() {
        if (head == null) {
            return;
        }

        head = head.next;

        if (head != null) {
            head.prev = null;
        }
    }

    void deleteByValue(int val) {
        Node temp = head;

        while (temp != null && temp.data != val) {
            temp = temp.next;
        }

        if (temp == null) {
            return;
        }

        if (temp.prev != null) {
            temp.prev.next = temp.next;
        } else {
            head = temp.next;
        }

        if (temp.next != null) {
            temp.next.prev = temp.prev;
        }
    }

    void display() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {
        DLL list = new DLL();

        list.insertAtHead(20);
        list.insertAtHead(10);
        list.insertAtTail(30);
        list.insertAtTail(40);

        list.display();
    }
}