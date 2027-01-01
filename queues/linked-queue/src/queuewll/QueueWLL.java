/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package queuewll;

/**
 *
 * @author sayyam
 */
public class QueueWLL {

    public static void main(String[] args) {
        
//        QLL<String> q = new QLL<>();
//        q.enqueue("a");
//        q.enqueue("b");
//        q.enqueue("c");
//        q.enqueue("d");
//        System.out.println(q.getsize());  
//        q.traverse();
//              
//        q.dequeue();
//        q.dequeue();
////        q.dequeue();
//        q.enqueue("A");
//        q.enqueue("B");
//        q.enqueue("C");
//        
//        q.dequeue();
//        q.dequeue();
//        q.dequeue();
//        
//        q.traverse();
//        
//        q.peek();
//        System.out.println(q.getsize());
        
        Books b = new Books("Physics", 200, 1);
        Books b2 = new Books("Math", 300, 3);
        
        QLL<Books> q2 = new QLL<>();
        
        q2.enqueue(b);
        q2.enqueue(b2);
        q2.traverse();
        q2.dequeue();
        q2.peek();
        q2.traverse();
    }
    
}
