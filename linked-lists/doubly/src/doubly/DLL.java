/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package doubly;

/**
 *
 * @author sayyam
 */
public class DLL<T> {
    
    class Node {
        T data;
        Node next;
        Node pre;
    }
    
    Node start;
    Node end;
    
    public void insertAtStart(T value){
        Node n = new Node();
        n.data = value;
        n.pre = null;
        n.next = null;
        if(start == null){
            start = end = n;
        }else{
            n.next = start;
            start.pre = n;
            start = n;
        }
    }
    
    public void insertAtEnd(T value){
        Node n = new Node();
        n.data = value;
        n.next = null;
        if(start == null){
            start = end = n;
        }
        else{
            n.pre = end;
            end.next = n;
            end = n;
        }
    }
    
    public T deleteAtStart(){
        if(start == null){
            System.out.println("List is empty");
            return null;
        }else if(start == end){
            T value = start.data;
            start = end = null;
            return value;
        }else{
            T value = start.data;
            start = start.next;
            start.pre = null;
            return value;
        }
    }
    
    public T deleteAtEnd(){
        if(start == null){
            System.out.println("List is empty");
            return null;
        }else if(start == end){
            T value = start.data;
            start = end = null;
            return value;
        }else{
            T value = end.data;
            end = end.pre;
            end.next = null;
            return value;
        }
    }
    
    public void traverse(){
        if(start == null){
            System.out.println("List is empty");
        }else{
            Node t = start;
            while(t != null){
                System.out.print(t.data + "->");
                t= t.next;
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
