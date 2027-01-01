/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package circularll;

/**
 *
 * @author sayyam
 */
public class CircularLL {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        CLL<Integer> c = new CLL<Integer>();
        
        c.insertAtStart(2);
        c.insertAtStart(1);
        c.insertAtEnd(3);
        c.deleteAtEnd();
        c.deleteAtStart();
        c.traverse();
    }
    
}
