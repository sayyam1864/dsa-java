/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package stacki;

/**
 *
 * @author sayyam
 */
public class ST{ 
    
   static int nsize = 20;
   int[] arr = new int[nsize];
   int top = -1;
   
   public boolean isEmpty(){
       return top <= -1;
   }
   
   public boolean isFull(){
       return top >= nsize-1;
   }
   
   public void push(int value){
       if(isFull()){
           System.out.println("Stack OverFlow");
       }else{
           top++;
           arr[top] = value;
           System.out.println(value + " is pushed into the stack");
       }
   }
   
   public int pop(){
       if(isEmpty()){
           System.out.println("Stack UnderFlow");
           return -9999;
       }else{
           System.out.println(arr[top] + " is popped out of the stack");
           return arr[top--];
       }
   }
   
   public int peek(){
       if(isEmpty()){
           System.out.println("Stack UnderFlow");
           return -9999;
       }
       else{
           System.out.println(arr[top] + " is at the top of the stack.");
           return arr[top];
       }
   }
   
   public int size(){
       return (top + 1);
   }
}
