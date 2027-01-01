/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package queuewitharray;

/**
 *
 * @author sayyam
 */
public class QueueWithArray {

    public static void main(String[] args) {
        
        Q q = new Q(5);
        
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        q.enqueue(4);
        q.enqueue(6);

        
        q.dequeue();
        q.enqueue(5);
        q.traverse();
    }
    
}
