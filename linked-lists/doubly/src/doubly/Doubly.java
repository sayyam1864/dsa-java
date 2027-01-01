/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package doubly;

/**
 *
 * @author sayyam
 */
public class Doubly {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        DLL<Integer> d = new DLL<Integer>();
        d.insertAtStart(1);
        d.insertAtEnd(2);
        d.traverse();
        d.search(1);
    }
    
}
