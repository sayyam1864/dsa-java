/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package queuewitharray;

/**
 *
 * @author sayyam
 */
public class Q {
    
    private static int size;
    int[] arr;
    int F,R;
    int count;
    
    Q(int size){
        this.size = size;
        this.arr = new int[size];
        this.F = -1;
        this.R = -1;
        this.count = 0;
    }
    
    public void setSize(int size){
        this.size = size;
    }
    
    public boolean isEmpty(){
        return F == -1;
    }
    
    public boolean isFull(){
        return (R + 1)%size == F;
    }
    
    public void enqueue(int value){
        if(isFull()){
            System.out.println("Queue is full");
        }
        else if(R == -1){
            F = R = 0;
            arr[R] = value;
            count++;
            System.out.println(value + " is added in the Queue.");
        }
        else{
            R = (R + 1)%size;
            arr[R] = value;
            count++;
            System.out.println(value + " is added in the Queue.");
        }
    }
    
    public int dequeue(){
        if(isEmpty()){
            System.out.println("Queue is empty.");
            return -9999;
        }        
        else if(F >= R){
            int value = arr[F];
            F = R = -1;
            count--;
            return value;
        }
        else{
            int value = arr[F];
            F = (F + 1)%size;
            count--;
            return value;
        }
        
    }
    
    public void traverse(){
        if(isEmpty()){
            System.out.println("Queue is empty.");
        }else if(F == R){
            System.out.println("Front--> " + arr[R] + " <--Rear");
        }else{
            int temp = F;
            System.out.print("Front--> ");
            do{
                System.out.print(arr[temp]);
                if(temp != R){
                    System.out.print(",");
                }
                temp = (temp + 1) % size;
            }while(temp != F);
            System.out.println(" <--Rear");
        }
    }
    
    public void peek(){
        System.out.println(arr[F]);
    }
    
    public int getSize(){
        return count;
    }
    
}
