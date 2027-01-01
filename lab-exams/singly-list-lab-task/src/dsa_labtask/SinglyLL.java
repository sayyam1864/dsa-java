/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa_labtask;

/**
 *
 * @author sayyam
 */
public class SinglyLL<T> {
    class Node{
        T data;
        Node next;
    }
    
    Node start;
    
    public void insertAtStart(T value){
        Node n = new Node();
        n.data = value;
        n.next = start;
        start = n;
    }
    
    public void insertAtEnd(T value){
        Node n = new Node();
        n.data = value;
        n.next = null;
        if(start == null){
            start = n;
        }
        else{
            Node t = start;
            while(t.next != null){
                t = t.next;  
                t.next = n;
            }           
        }
    }
    
    public T deleteAtStart(){
        if(start == null){
            System.out.println("List is empty");
            return null;
        }
        else{
            T value = start.data;           
            start = start.next;
            return value; 
        }
    }
    
    public T deleteAtEnd(){
         T value;
        if(start == null) {
            System.out.println("Nothing is in list to delete");
            return null;   
        } else if(start.next == null) {
            value = start.data;
            start = null;
            return value;
        } else {
           Node t1, t2 = null;
           t1 = start;
           while(t1.next != null) {
               t2 = t1;
               t1 = t1.next;
           }
           value = t1.data;
           t2.next = null;
           t1 = null; 
           return value;
        }

    }
    
    public void trevarse(){
        if(start == null){
            System.out.println("List is empty");
        }
        else{
            Node t = start;
            while(t != null){
                if(t.next != null){
                System.out.print(t.data + "-->" + t.next);
                }else{
                    System.out.print(t.data + "-->");
                }
                t = t.next;
            }
            System.out.println("null");
        }
    }
    
    public Node search(T key){
        if(start == null){
            System.out.println("List is empty");
            return null;
        }else{
            Node t = start;
            while(t.next != null){
                if(t.data == key){
                    System.out.println("found at" + t);
                    return t;
                } t= t.next;
            }
        }
        return null;
    }
    
}
