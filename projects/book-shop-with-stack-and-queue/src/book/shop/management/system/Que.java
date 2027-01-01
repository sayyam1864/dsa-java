/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package book.shop.management.system;

/**
 *
 * @author sayyam
 */
public class Que<T> {
    
    class Node{
        T data;
        Node next;
        
        Node(T data){
            this.data = data;
        }
    }
    
    private Node F,R = null;
    private int size = 0;
    
    public boolean isEmpty(){
        return F == null;
    }
    
    public void enqueue(T value){
        Node n = new Node(value);
        if(isEmpty()){
            F = R = n;
        }
        else{
            R.next = n;
            R = n;
        }
        size++;
    }
    
    public T dequeue(){
        if(isEmpty()){
            System.out.println("Queue is empty.");
            return null;
        }else{
            T value = F.data;
            F = F.next;
            size--;
            if(F == null){
                R = null;
            }
            return value;
        }
    }
    
    public void traverse(){
        
        if(isEmpty()){
            System.out.println("Queue is empty.");
        }else{
            Node temp = F;
            System.out.print("F<-- ");
            while(temp != null){
                System.out.print(temp.data);
                if(temp.next != null){
                    System.out.print(",");
                }
                temp = temp.next;
                }
                System.out.println(" -->R");
            }
    }
    
    public void peek(){
        if(isEmpty()){
        System.out.println("Queue is empty.");
        }else
            System.out.println(F.data);
    }
    
    public int getsize(){
        return size;
    }
    
    public class QueueIterator implements java.util.Iterator<T> {
        private Node current = F;

        @Override
        public boolean hasNext() {
            return current != null;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new java.util.NoSuchElementException();
            }
            T value = current.data;
            current = current.next;
            return value;
        }
    }


    public java.util.Iterator<T> iterator() {
        return new QueueIterator();
    }
}

