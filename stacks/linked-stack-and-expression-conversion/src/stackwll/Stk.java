/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package stackwll;

/**
 *
 * @author sayyam
 */
public class Stk<T> {
    
    class Node{
        T data;
        Node link;
        
    }
    Node top = null;
    
    public boolean isEmpty(){
        return top == null;
    }
    
    public void push(T value){
        Node n = new Node();
        n.data = value;
        n.link = top;
        top = n;
//        System.out.println( value + " is pushed into the stack");
    }
    
    public T pop(){
        if(isEmpty()){
            return null;
        }else{
            T value = top.data;
            top = top.link;
//            System.out.println(value + " is popped out of stack");
            return value;
        }
    }
    
    public T peek(){
        if(!isEmpty()){
            return top.data;
        }
        return null;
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
    
}
