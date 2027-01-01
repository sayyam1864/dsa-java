/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package avl_tree;

/**
 *
 * @author sayyam
 */
public class MainAVL {

    public static void main(String[] args) {
        AVL_Tree tree = new AVL_Tree();
        
        tree.insert(10);
        tree.insert(-20);
        tree.insert(30);
        tree.insert(-10);
        tree.insert(50);
        tree.insert(-30);
        
        tree.inOrder();
        System.out.println();
        
        tree.insert(-30);
        tree.insert(-20);
        tree.insert(-10);
        
        tree.inOrder();
        System.out.println();
        
        tree.insert(30);
        tree.insert(20);
        tree.insert(-10);
        
        tree.inOrder();
        System.out.println();

        tree.insert(50);
        tree.insert(-10);
        tree.insert(30);
        tree.insert(-20);
        tree.insert(70);
        tree.insert(20);
        tree.insert(-5);
        
        tree.inOrder();
        System.out.println();
        
        tree.deleteNode(-10);
        tree.deleteNode(-20);
        
        tree.inOrder();
        System.out.println("\nHeight of the tree is " + tree.getTreeHeight());
        
        System.out.println(tree.getLevel());
    }
    
}
