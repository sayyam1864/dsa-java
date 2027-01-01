/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trees;

/**
 *
 * @author sayyam
 */
public class MainBST {

    public static void main(String[] args) {

        BinarySearchTree tree = new BinarySearchTree();
       
        tree.insert(50);
        tree.insert(-10);
        tree.insert(30);
        tree.insert(-20);
        tree.insert(70);
        tree.insert(20);
        tree.insert(-5);
        System.out.println("InOrder");
        tree.inOrder();
        System.out.println("\nPreOrder");
        tree.preOrder();
        System.out.println("\nPostOrder");
        tree.postOrder();
        
        System.out.println("\n");
        
        tree.searchKey(-20);
        tree.searchKey(-10);
        tree.searchKey(100);
        
        tree.deleteNode(-10);
        tree.inOrder();
        System.out.println();
        tree.deleteNode(30);
        tree.inOrder();
        System.out.println();
        tree.deleteNode(-5);
        tree.inOrder();

        tree.insert(25);
        tree.insert(-15);
        tree.insert(35);
        tree.insert(-20);
        tree.insert(10);
        tree.insert(-5);
        tree.insert(40);
        
        tree.inRange();
       
    }

}
