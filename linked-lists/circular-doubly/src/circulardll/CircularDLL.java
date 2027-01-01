/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package circulardll;


/**
 *
 * @author sayyam
 */
public class CircularDLL {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        CDLL<String> n = new CDLL<String>();
        n.insertAtStart("Ali");
        n.insertAtStart("Mateen");
        n.insertAtEnd("Sayyam");
        n.deleteAtStart();
        n.deleteAtEnd();
        n.travers();
    }
    
}
