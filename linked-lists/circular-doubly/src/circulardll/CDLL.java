/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package circulardll;

/**
 *
 * @author sayyam
 */
public class CDLL<T> {
    
    class Node{
        T data;
        Node next;
        Node pre;
    }
    
    Node start, end;
    
    public void insertAtStart(T value){
        Node n = new Node();
        n.data = value;
        if(start == null){
            start = end = n;
            start.next = start;
            start.pre = start;
        }
        else{
            n.next = start;
            n.pre = end;
            start.pre = n;
            end.next = n;
            start = n;
        }
    }
    
    public void insertAtEnd(T value){
        Node n = new Node();
        n.data = value;
        
        if(start == null){
            start = end = n;
            start.next = start;
            start.pre = start;
        }
        else{
            n.next = start;
            n.pre = end;
            start.pre = n;
            end.next = n;
            end = n;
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
            start.pre = end;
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
        }
        else{
            T value = end.data;
            end = end.pre;
            end.next = start;
            start.pre = end;
            return value;
        }
    }
    
    public void travers(){
        if(start == null){
            System.out.println("List is empty");
        }
        else{
            Node t = start;
            do{
                System.out.print(t.data + "->");
                t = t.next;
            }while(t != start);
        }System.out.println("(Back to start)");
    }
    
    public void search(T key){
        if(start == null){
            System.out.println("list is empty");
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
        System.out.println("Not Found");
    }
}
