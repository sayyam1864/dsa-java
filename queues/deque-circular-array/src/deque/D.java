/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deque;

/**
 *
 * @author sayyam
 */
public class D {
    private int size;
    private int a[];
    int F,R;
    int count;
    
    public D(int size){
        this.size = size;
        this.a = new int[size];
        this.F = -1;
        this.R = -1;
        this.count = 0;
    }
    
    public boolean isEmpty(){
        return F == -1;
    }
    
    public boolean isFull(){
        return ((F == 0 && R == size - 1) || (F == R + 1));
    }
    
    public void insertfront(int value){
        if(isFull()){
            System.out.println("Full");
        }
        else if(F == -1){
            F = R = 0;
        }
        else if(F == 0){
            F = size - 1;
        }
        else
            F = F - 1;
        
        a[F] = value;
    }
    
    public void insertrear(int value){
        if(isFull()){
            System.out.println("Full");
        }
        else if(F == -1){
            F = R = 0;
        }
        else if(R == size - 1){
            R = 0;
        }
        else
            R = R + 1;
        
        a[R] = value;
    }
    
    public int deletefront(){
        if(isEmpty()){
            System.out.println("Empty");
        }
        int value = a[F];
        if(F == R){   
            F = R = -1;
        }
        else if(F == size - 1){
            F = 0;
        }
        else
            F++;
        
        return value;
    }
    
    public int deleterear(){
        if(isEmpty()){
            System.out.println("Empty");
        }
        int value = a[R];
        if(F == R){
            F = R = -1;
        }
        else if(R == 0){
            R = size - 1;
        }
        else
            R--;
        
        return value;
    }
    int getFront(){
        if (isEmpty()) {
            System.out.println(" Underflow");
            return -1;
        }
        return a[F];
    }

    int getRear(){
        if (isEmpty() || R < 0) {
            System.out.println(" Underflow\n");
            return -1;
        }
        return a[R];
    }
}
