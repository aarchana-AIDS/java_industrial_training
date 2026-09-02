package oops.DataStructure.LinkedList.StackUsingLinkedList;

    class Stack {

        // Node class
        class Node {
            int data;
            Node next;

            Node(int data) {
                this.data = data;
                this.next = null;
            }
        }

        Node top = null;

        // Push operation
        void push(int data) {
            Node newNode = new Node(data);
            newNode.next = top;
            top = newNode;
            System.out.println(data + " pushed into stack");
        }

        // Pop operation
        void pop() {
            if (top == null) {
                System.out.println("Stack Underflow");
                return;
            }

            System.out.println(top.data + " popped from stack");
            top = top.next;
        }

        // Peek operation
        void peek() {
            if (top == null) {
                System.out.println("Stack is empty");
            } else {
                System.out.println("Top element: " + top.data);
            }
        }

        // Display operation
        void display() {
            if (top == null) {
                System.out.println("Stack is empty");
                return;
            }

            Node temp = top;
            System.out.println("Stack elements:");

            while (temp != null) {
                System.out.println(temp.data);
                temp = temp.next;
            }
        }

        public static void main(String[] args) {
            Stack s = new Stack();

            s.push(10);
            s.push(20);
            s.push(30);

            s.display();

            s.peek();

            s.pop();

            s.display();
        }
    }
