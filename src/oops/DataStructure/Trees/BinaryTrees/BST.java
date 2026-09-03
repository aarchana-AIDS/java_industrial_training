package oops.DataStructure.Trees.BinaryTrees;

class Node1 {
    int data;
    Node left;
    Node right;

    Node1(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

public class BST {
    Node root;

    BST() {
        root = null;
    }

    // Insert
    private Node insertRec(Node root, int key) {
        if (root == null) {
            return new Node(key);
        }

        if (key < root.data) {
            root.left = insertRec(root.left, key);
        } else if (key > root.data) {
            root.right = insertRec(root.right, key);
        }

        return root;
    }

    void insert(int key) {
        root = insertRec(root, key);
    }

    // Search
    private boolean searchRec(Node root, int key) {
        if (root == null) {
            return false;
        }

        if (key == root.data) {
            return true;
        } else if (key < root.data) {
            return searchRec(root.left, key);
        } else {
            return searchRec(root.right, key);
        }
    }

    boolean search(int key) {
        return searchRec(root, key);
    }
    //Delete
    private Node removeRec(Node root,int key){
        if(root==null){
            return null;
        }
        if(key<root.data){
            root.left=removeRec(root.left,key);
        }else if(key>root.data){
            root.right=removeRec(root.right,key);
        }else {
            //found the node to be deleted
            //case 1 Node with 0 or 1 child
            if(root.left==null) {
                return root.right;
            }else if(root.right==null){
                return root.left;
            }
            //case2 Node with 2 children
            Node successor=findSuccessor(root.right);
            root.data=successor.data;
            root.right=removeRec(root.right,successor.data);
        }
        return root;

    }
    private Node findSuccessor(Node node){
        while(node.left!=null){
            node=node.left;
        }return node;
    }
    void remgove(int key){

        root=removeRec(root,key);
    }
    // DFS - Inorder Traversal
    static void DFS(Node root) {
        if (root == null) {
            return;
        }

        DFS(root.left);
        System.out.print(root.data + " ");
        DFS(root.right);
    }
}

class Driver {
    public static void main(String[] args) {

        BST bst = new BST();

        bst.insert(100);
        bst.insert(50);
        bst.insert(180);
        bst.insert(30);
        bst.insert(70);


        System.out.println("Search 70: " + bst.search(70));

        System.out.print("DFS Inorder: ");
        BST.DFS(bst.root);

        System.out.println();

        System.out.println("Search 60: " + bst.search(60));
    }
}