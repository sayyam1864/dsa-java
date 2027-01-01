/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package queuecll;

/**
 *
 * @author sayyam
 */
public class Q<T> {
    
    class Node{
        T data;
        Node next;
        
        Node(T value){
            this.data = value;
        }
    }
    
    Node F,R = null;
    
    public boolean isEmpty(){
        return F == null;
    }
    
    public void enqueue(T value){
        Node n = new Node(value);
        if(isEmpty()){
            F = R = n;
            R.next = n;
        }
        else{
            R.next = n;
            R = n;
            R.next = F;
        }
    }
    
    public T dequeue(){
        if(isEmpty()){
            System.out.println("Queue is empty.");
            return null;
        }else if(F == R){
            T value = F.data;
            F = R = null;
            return value;
        }
        else{
            T value = F.data;
            F = F.next;
            R.next = F;
            return value;
        }
    }
    
    public void traverse(){
        Node temp = F;
        if(isEmpty())
            System.out.println("Queue is empty.");
        else{
            System.out.print("F-->");
            do{
                System.out.print(temp.data);
                if(temp != R){
                    System.out.print(",");
                }
                temp = temp.next;
            }while(temp != F);
            System.out.println("<--R");
        }
    }
    
}
