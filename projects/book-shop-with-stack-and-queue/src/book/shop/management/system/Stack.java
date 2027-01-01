/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package book.shop.management.system;

/**
 *
 * @author sayyam
 */
public class Stack<T> {
    
    class Node{
        T data;
        Node link;
        
    }
    Node top = null;
    
    public boolean isEmpty(){
        if(top == null){
            System.out.println("Stack Under flow");
            return true;
        }    
        else return false;
    }
    
    public void push(T value){
        Node n = new Node();
        n.data = value;
        n.link = top;
        top = n;
        System.out.println( value + " is pushed into the stack");
    }
    
    public T pop(){
        if(isEmpty()){
            System.out.println("Stack UnderFlow");
            return null;
        }else{
            T value = top.data;
            top = top.link;
            System.out.println(value + " is popped out of stack");
            return value;
        }
    }
    
    public void peek(){
        if(!isEmpty()){
            System.out.println("The value at top is " + top.data);
        }
    }
    
    public void print(){
        Node t = top;
        System.out.println("\n      Status      ");
        System.out.println("|___________________|");
        while(t != null){
            System.out.println("|       " + t.data + "          |");
            System.out.println("|___________________|");
            t = t.link;
        }
    }
    
    public class StackIterator implements java.util.Iterator<T> {
        private Node current = top;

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
            current = current.link;
            return value;
        }
    }

    public java.util.Iterator<T> iterator() {
        return new StackIterator();
    }

    public T findCustomer(String name) {
        java.util.Iterator<T> iterator = iterator();
        while (iterator.hasNext()) {
            T customer = iterator.next();
            if (customer.toString().equalsIgnoreCase(name)) {
                return customer;
            }
        }
        return null;
    }
    
}

