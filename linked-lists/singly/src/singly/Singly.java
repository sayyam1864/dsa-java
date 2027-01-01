/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package singly;

/**
 *
 * @author sayyam
 */
public class Singly {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        SLL<String> n = new SLL<String>();
        n.insertAtStart("Ali");
        n.insertAtStart("Mateen");
        n.insertAtEnd("Sayyam");
        n.insertAtEnd("Saad");
        n.insertAtStart("Obaid");
        n.deleteAtStart();
        n.deleteAtEnd();
        n.deleteAtEnd();
        n.traverse();
    }
    
}
