/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package circularll;

/**
 *
 * @author sayyam
 */
public class CLL<T> {
    
    class Node{
        T data;
        Node next;
    }
    
    Node start,end;
    
    public void insertAtStart(T value){
        Node n = new Node();
        n.data = value;
        if(start == null){
            start = end = n;
            end.next = start;
        }
        else{
            n.next = start;
            start = n;
            end.next = start;
        }        
    }
    
    public void insertAtEnd(T value){
        Node n = new Node();
        n.data = value;
        
        if(start == null){
            start = end = n;
            end.next = start;
        }
        else{
            end.next = n;
            end = n;
            n.next = start;
        }
    }
    
    public T deleteAtStart(){
        if(start == null){
            System.out.println("List is already empty");
            return null;
        }else if(start == end){
            T value = start.data;
            start = end = null;
            return value;
        }else{
            T value = start.data;
            start = start.next;
            end.next = start;
            return value;
        }
    }
    
    public T deleteAtEnd(){
        if(start == null){
            System.out.println("List is already empty");
            return null;
        }else if(start == end){
            T value = start.data;
            start = end = null;
            return value;
        }else{
            T value = end.data;
            Node t = start;
            while(t.next != end){
                t = t.next;
            }
            t.next = start;
            end = t;
            return value;
        }
    }
    
    public void traverse(){
        if(start == null){
            System.out.println("List is empty");
        }else{
            Node t = start;
            do{
                System.out.print(t.data + "->");
                t = t.next;
            }while(t != start);
            System.out.println("(Back to start)");
        }
    }
    
    public void search(T key){
        if(start == null){
            System.out.println("List is empty");
            return;
        }else{
            Node t = start;
            do{
                if(t.data.equals(key)){
                    System.out.println("Found");
                    return;
                }
                t = t.next;
            }while(t != start);
        }
        System.out.println("Not Found.");
    }
}
