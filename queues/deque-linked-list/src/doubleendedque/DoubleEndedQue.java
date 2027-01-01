/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package doubleendedque;

/**
 *
 * @author sayyam
 */
public class DoubleEndedQue {

    public static void main(String[] args) {
        DEQ<Integer> q = new DEQ<>();
        
        q.enqueueFront(1);
        q.enqueueFront(2);
        q.enqueueFront(3);
        q.enqueueRear(4);
        q.traverse();
    }
    
}
