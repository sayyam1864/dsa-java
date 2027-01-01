/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package singlywer;

/**
 *
 * @author sayyam
 */
public class SinglyWER {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        SLLWER<Integer> n = new SLLWER<Integer>();
        
        n.insertAtStart(2);
        n.insertAtEnd(3);
        n.insertAtStart(1);
        n.search(12);
        n.traverse();
    } 
}
