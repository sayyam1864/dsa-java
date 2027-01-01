/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midlab;

/**
 *
 * @author sayyam
 */
public class Q<Ticket> {
    
    class Node{
        Ticket data;
        Node next;
        
        Node(Ticket value){
            this.data = value;
        }
    }
    
    Node F,R = null;
    int size = 2;
    int count;

    public boolean isEmpty(){
        return F == null;
    }
    
    public void enqueue(Ticket value){
        Node n = new Node(value);
        if(isEmpty()){
            F = R = n;
            count++;
        }else{
            if(count != size){
                R.next = n;
                R = n;
                count++;
            }
            else{
                System.out.println("Can't add more than " + size + " customers.");
            }
        }
        
    }
    
    public Ticket dequeue(){
        if(isEmpty()){
            System.out.println("Queue is empty.");
            return null;
        }
        else{
            Ticket value = F.data;
            F = F.next;
            count--;
            if(F == null){
                R = null;
            }
            return value;
        }
    }
    
    public int getSize(){
        return count;
    }
    
    public void traverse(){
        
        if(isEmpty()){
            System.out.println("Queue is empty.");
        }else{
            Node temp = F;
            while(temp != null){
                System.out.print(temp.data);
                if(temp.next != null){
                    System.out.print(",");
                }
                temp = temp.next;
                }
            }
    } 
}
