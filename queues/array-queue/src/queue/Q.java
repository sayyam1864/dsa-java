/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package queue;

/**
 *
 * @author sayyam
 */
public class Q {
    
    private final int size;
    int[] arr;
    int F,R;
    int count;
    
    public Q(int size){
        this.size = size;
        this.arr = new int[size];
        this.F = -1;
        this.R = -1;
        this.count = 0;
    }
    
    public boolean isEmpty(){
        return R == -1;
    }
    
    public boolean isFull(){
        return R == size - 1;
    }
    
    public void enQueue(int value){
        if(isFull()){
            System.out.println("Queue is Full.");
        }
        else if(R == -1){
            F = R = 0;
            arr[R] = value;
            count++;
            System.out.println(value + " is added in the Queue.");
        }
        else{
            arr[++R] = value;
            count++;
            System.out.println(value + " is added in the Queue.");
        }
    }
    
    public int deQueue(){
        if(isEmpty()){
            System.out.println("Queue is Empty.");
            return -1;
        }
        else if(F >= R){
            int value = arr[F];
            F = R = -1;
            count--;
            System.out.println(value + " is removed from the Queue.");
            return value;
        }
        else{
            int value = arr[F];
            F++;
            count--;
            System.out.println(value + " is removed from the Queue.");
            return value;
        }
    }
    
    public void peek(){
        if(isEmpty()){
            System.out.println("Queue is empty");
        }
        else{
            System.out.println(arr[F] + " is at the front of the Queue");
        }
    }
    
    public void trevarse(){
        if(isEmpty()){
            System.out.println("Queue is empty.");
        }
        else if(F == R){
            System.out.println("Fron<-- " + arr[R] + " --Rear");
        }
        else{
            int temp = F;
            System.out.print("Front<-- ");
            do{
                System.out.print(arr[temp] + ",");
                temp++;
            }while(temp != R);
            System.out.println(arr[R] + " -->Rear");
        }
    }
    
    public int size(){
        return count;
    }
}
