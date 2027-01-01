/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dsa_labtask;

/**
 *
 * @author sayyam
 */
public class DSA_LabTask {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        SinglyLL<Integer> n = new SinglyLL<Integer>();
        n.insertAtStart(20);
        n.insertAtStart(10);
        n.insertAtEnd(30);
        n.search(30);
    }
    
}
