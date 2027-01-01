/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trees;

/**
 *
 * @author sayyam
 */
public class BinarySearchTree {

    class Node {
        int key;
        Node left;
        Node right;
        
        Node(int item){
            this.key = item;
            this.left = this.right = null;
        }
    }
        
    Node root = null; 
    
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
    
    public void deleteNode(int value){
        root = deleteNodeRec(root, value);
    }
    private Node deleteNodeRec(Node root,int value){
        if(root == null){
            System.out.println("Value not found");
            return null;
        }
        if(value < root.key){
            root.left = deleteNodeRec(root.left, value);
        }
        else if(value > root.key){
            root.right = deleteNodeRec(root.right, value);
        }else{
            
            if(root.left == null && root.right == null){
                return null;
            }
            if(root.left == null){
                return root.right;
            }else if(root.right == null){
                return root.left;
            }
            
            int successor = searchMinRec(root.right);
            
            root.key = successor;
            
            root.right = deleteNodeRec(root.right, successor);
        }
        return root;
    }
    
    
    public void inRange(){
        inRangeRec(root);
    }
        
    private void inRangeRec(Node root){
        if(root != null){
            inRangeRec(root.left);
            if(root.key >= -20 && root.key <= 30){
                System.out.print(root.key + " ");
            }
            inRangeRec(root.right);
        }
    }
}

