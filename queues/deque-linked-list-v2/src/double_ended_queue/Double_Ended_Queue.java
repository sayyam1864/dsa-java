/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package double_ended_queue;

/**
 *
 * @author sayyam
 */
public class Double_Ended_Queue {

    public static void main(String[] args) {
        
        DE<Integer> Q = new DE<>();
        
        Q.enqueueFront(1);
        Q.enqueueFront(2);
        Q.enqueueFront(3);
        Q.trevarse();
        
        
    }
    
}
