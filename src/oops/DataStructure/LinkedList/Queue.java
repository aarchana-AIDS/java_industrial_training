package oops.DataStructure.LinkedList;

public class Queue {
    int[] arr;
    int front;
    int back;
    int size;

    Queue(int size){
        this.size=size;
        arr=new int[size];
        front=-1;

    }
    void push(int val){
        if(back==size-1){
            System.out.println("overflown");
            return;
        }
        back++;
        arr[back]=val;
        if(front==-1){
            front++;
        }
    }
    void pop(){
        if(front==-1 || front>back){
            System.out.println("underflown");
            return;
        }
        arr[front]=0;
        front++;
    }
    int peek(){
        if(front==-1 || front>back){
            System.out.println("underflown");
            return-1;
        }
        return arr[front];
    }
    boolean isEmpty(){
        return(front==-1 || front>back);
    }
}
