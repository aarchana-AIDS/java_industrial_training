package oops.DataStructure.Trees.BinaryTrees;

import java.util.LinkedList;
import java.util.Queue;

class Node{
    int data;
    Node left;
    Node right;

    Node(int data){
        this.data=data;
        this.left=left;
        this.right=right;
    }
}
public class BinaryTree{
    static Node createNode(int val){
        return new Node(val);
    }
    static void BFS(Node root){
        Queue<Node> q=new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            Node front=q.poll();
            System.out.println(front.data+" ");
            if(front.left!=null){
                q.offer(front.left);
            }
            if(front.right!=null){
                q.offer(front.right);
            }
        }
    }
    static void DFS(Node root){
        if(root==null){
            return;
        }
        //pre order
        System.out.println(root.data+" ");
        DFS(root.left);
        DFS(root.right);
        //In order
        DFS(root.left);
        System.out.println(root.data+" ");
        DFS(root.right);
        //post order
        DFS(root.left);
        DFS(root.right);
        System.out.print(root.data+ " ");

    }


    public static void main(String[] args) {
        //level 1
        Node root=createNode(1);
        //level 2
        root.left=createNode(2);
        root.right=createNode(3);
        //level 3
        root.left.left=createNode(4);
        root.left.right=createNode(5);
        root.right.left=createNode(6);
        root.right.right=createNode(7);
        //level 4
        root.left.right.left=createNode(8);
        root.right.left.left=createNode(15);
        root.right.left.right=createNode(9);

        DFS(root);
    }
}