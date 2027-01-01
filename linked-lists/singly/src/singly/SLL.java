/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package singly;

/**
 *
 * @author sayyam
 */
public class SLL<T> {
    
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
            }
            t.next = n;
        }
    }
        public T deleteAtStart(){        
        if(start == null){
            System.out.println("List is already empty");
            return null;
        }
        else{
            T value = start.data;
            start = start.next;
            return value;
        }
    }
    public T deleteAtEnd(){
        if(start == null){
            System.out.println("List is already empty");
            return null;
        }
        else if(start.next == null){
            T value = start.data;
            start = start.next;
            return value;
        }else{
            Node t1 = start, t2 =null;
            while(t1.next != null){
                t2 = t1;
                t1 = t1.next;
            }
            T value = t1.data;
            t2.next = null;
            return value;
        }
    }
    
    public void traverse(){
        if(start == null){
            System.out.println("List is empty");
        }else{
            Node t = start;
            while(t != null){
                System.out.print(t.data + "-->");
                t = t.next;
            }
            System.out.println("null");
        }
    }
    
    public T search(T key){
        if(start == null){
            System.out.println("List is empty");
            return null;
        }else{
            Node t = start;
            while(t != null){
                if(t.data.equals(key)){
                    System.out.println("Found");                                     
                    return t.data;
                }
                t = t.next; 
            }
        }
        System.out.println("Not Found");
        return null;
    }
}
