/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package queuecll;

/**
 *
 * @author sayyam
 */
public class QueueCLL {

    public static void main(String[] args) {
        
        Q<Integer> q = new Q<>();
        
        q.enqueue(1);
        q.enqueue(2);       
        q.enqueue(3);
        q.dequeue();
        q.dequeue();
        q.dequeue();
        q.enqueue(5);
        q.traverse();
    }
    
}
