/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package queue;

/**
 *
 * @author sayyam
 */
public class Queue {

    public static void main(String[] args) {
        Q q = new Q(8);
        
        q.enQueue(1);
        q.enQueue(2);
        q.enQueue(3);
        q.enQueue(4);
        q.enQueue(5);
        q.enQueue(9);
        System.out.println(q.size());
        q.deQueue();
        q.deQueue();
        q.deQueue();
        q.deQueue();
        System.out.println(q.size());
        q.deQueue();
        q.deQueue();
        System.out.println(q.size());
        System.out.println(q.size());
        q.enQueue(1);
        q.enQueue(2);
        q.peek();
        q.trevarse();
    }
    
}
