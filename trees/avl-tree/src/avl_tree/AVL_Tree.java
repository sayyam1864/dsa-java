/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package avl_tree;

/**
 *
 * @author sayyam
 */
public class AVL_Tree {
    
     class Node {
        int key, height;
        Node left;
        Node right;
        
        Node(int item){
            this.key = item;
            this.height = 1;
            this.left = this.right = null;
        }
    }
        
    Node root = null; 
    
    private int getHeight(Node root){
        return root == null? 0 : root.height;
    }
    
    
    private int getBalanceF(Node root){
        return root == null? 0 : getHeight(root.left) - getHeight(root.right);
    }
    
    private Node rotateRight(Node y) {
        Node x = y.left, T = x.right;
        x.right = y;
        y.left = T;

        y.height = (getHeight(y.left) > getHeight(y.right) ? getHeight(y.left) : getHeight(y.right)) + 1;
        x.height = (getHeight(x.left) > getHeight(x.right) ? getHeight(x.left) : getHeight(x.right)) + 1;

        return x;
    }

    
    private Node rotateLeft(Node x) {
        Node y = x.right, T = y.left;
        y.left = x;
        x.right = T;
       
        x.height = (getHeight(x.left) > getHeight(x.right) ? getHeight(x.left) : getHeight(x.right)) + 1;
        y.height = (getHeight(y.left) > getHeight(y.right) ? getHeight(y.left) : getHeight(y.right)) + 1;

        return y;
    }
    
    
    public void insert(int key){
        root = insertRec(root, key);
    }
        
    private Node insertRec(Node root,int value){
        if(root == null){
            root = new Node(value);
            return root;
        }
            
        if(value < root.key){
            root.left = insertRec(root.left, value);
        }
        else if(value > root.key){
            root.right = insertRec(root.right, value);
        }
        else
        return root;
        
        root.height = (getHeight(root.left) > getHeight(root.right) ? getHeight(root.left) : getHeight(root.right)) + 1;
        
        int balance = getBalanceF(root);

        if (balance > 1 && value < root.left.key) return rotateRight(root);
        
        if (balance < -1 && value > root.right.key) return rotateLeft(root);
        
        if (balance > 1 && value > root.left.key) {
            root.left = rotateLeft(root.left);
            return rotateRight(root);
        }
        
        if (balance < -1 && value < root.right.key) {
            root.right = rotateRight(root.right);
            return rotateLeft(root);
        }

        return root;
    }
    
    public void inOrder(){
        inOrderRec(root);
    }
        
    private void inOrderRec(Node root){
        if(root != null){
            inOrderRec(root.left);
            System.out.print(root.key + " ");
            inOrderRec(root.right);
        }
    }
    
    public void preOrder(){
        preOrderRec(root);
    }
        
    private void preOrderRec(Node root){
        if(root != null){
            System.out.print(root.key + " ");
            preOrderRec(root.left);           
            preOrderRec(root.right);
        }
    }
    
    public void postOrder(){
        postOrderRec(root);
    }
        
    private void postOrderRec(Node root){
        if(root != null){            
            postOrderRec(root.left);           
            postOrderRec(root.right);
            System.out.print(root.key + " ");
        }
    }
    
    public void searchKey(int value){
        searchKeyRec(root, value);
    }
    private void searchKeyRec(Node root, int value){
        if(root == null){
            System.out.println("Not found");
        }  
        else if(root.key == value){ 
            System.out.println("Value found");
        }
        else if(value < root.key){
            searchKeyRec(root.left, value);
        }
        else{
            searchKeyRec(root.right, value);
        }
    }
    
    public int searchMax(){
        return searchMaxRec(root);
    }
    
    private int searchMaxRec(Node root){
        if(root == null){
            System.out.println("Tree is empty");
            return -1;
        }
        if(root.right == null){
            return root.key;
        }
        
        return searchMaxRec(root.right);
    }
    
    public int searchMin(){
        return searchMinRec(root);
    }
    
    private int searchMinRec(Node root){
        if(root == null){
            System.out.println("Tree is empty");
            return -1;
        }
        if(root.left == null){
            return root.key;
        }
        
        return searchMinRec(root.left);
    }
    
    public void deleteNode(int value) {
        root = deleteNodeRec(root, value);
    }
    
    private Node deleteNodeRec(Node root, int value) {
        if (root == null) {
            System.out.println("Value not found");
            return null;
        }


        if (value < root.key) {
            root.left = deleteNodeRec(root.left, value);
        } else if (value > root.key) {
            root.right = deleteNodeRec(root.right, value);
        } else {

            if (root.left == null && root.right == null) {
                return null;
            }
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }

            int successor = searchMinRec(root.right);
            root.key = successor;
            root.right = deleteNodeRec(root.right, successor);
        }

        root.height = (getHeight(root.left) > getHeight(root.right) ? getHeight(root.left) : getHeight(root.right)) + 1;

        int balance = getBalanceF(root);


        if (balance > 1 && getBalanceF(root.left) >= 0) {
            return rotateRight(root);
        }


        if (balance > 1 && getBalanceF(root.left) < 0) {
            root.left = rotateLeft(root.left);
            return rotateRight(root);
        }



        if (balance < -1 && getBalanceF(root.right) <= 0) {
            return rotateLeft(root);
        }



        if (balance < -1 && getBalanceF(root.right) > 0) {
            root.right = rotateRight(root.right);
            return rotateLeft(root);
        }

        return root;
    }
    
    public int getTreeHeight() {
        return getHeight(root);
    }
    
    public int getLevel(){
        return levelRec(root);
    }
    private int levelRec(Node root){
        if(root == null){
            return 0;
        }
        int leftLevel = levelRec(root.left);
        int rightLevel = levelRec(root.right);
        
        int maxLevel;
        if(leftLevel > rightLevel){
            maxLevel = leftLevel;
        }
        else maxLevel = rightLevel;
        
        return maxLevel + 1;
    }
}

