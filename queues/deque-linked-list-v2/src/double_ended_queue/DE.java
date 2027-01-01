/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package double_ended_queue;

/**
 *
 * @author sayyam
 */
public class DE <T> {
    
    class Node {
        T data;
        Node next;
        Node pre;
        
        Node(T value){
            this.data = value;
            this.next = null;
            this.pre = null;
        }
    } 
    
    Node F = null;
    Node R = null;
    int size;
    
    public boolean isEmpty(){
        return F == null;
    }
    
    public void enqueueFront(T value){
        Node n = new Node(value);
        if(isEmpty()){
            F = R = n;
            F.next = n;
            F.pre = n;
        }
        else{
            n.data = value;
            F.pre = n;
            n.next = F;
            F = n;
            R.next = F;
            F.pre = R;
        }
        size++;
    }
    
    public void enqueueRear(T value){
        Node n = new Node(value);
        if(isEmpty()){
            F = R = n;
            F.next = n;
            F.pre = n;
        }
        else{
            R.next = n;
            n.pre = R;
            R = n;
            F.pre = R;
            R.next = F;
        }
        size++;
    }
    
    public T deleteFromFront(){
        if(isEmpty()){
            System.out.println("Queue Underflow");
            return null;
        }
        else{
            T value = F.data;
            F = F.next;
            F.pre = R;
            R.next = F;
            size--;
            return value;
        }
    }
    
    public T deleteFormRear(){
        if(isEmpty()){
            System.out.println("Queue UnderFlow");
            return null;
        }
        else{
            T value = R.data;
            R = R.pre;
            R.next = F;
            F.pre = R;
            size--;
            return value;
        }
        
    }
    
    public int getSize(){
        return size;
    }
    
    public void peekFront(){
        System.out.println(F.data);
    }
    
    public void peekRear(){
        System.out.println(R.data);
    }
    
    public void trevarse(){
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
            }while(temp != null);
            System.out.println(F.data + "<--R");
        }
    }
}
