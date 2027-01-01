/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package deque;

/**
 *
 * @author sayyam
 */
public class DEque {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        D dq = new D(5);

        System.out.println("Insert element at rear end  : 5 ");
        dq.insertrear(5);
 
        System.out.println("insert element at rear end : 10 ");
        dq.insertrear(10);
 
        System.out.println("get rear element : " + dq.getRear());
 
        dq.deleterear();
        System.out.println("After delete rear element new rear become : " + dq.getRear());
 
        System.out.println("inserting element at front end");
        dq.insertfront(15);
 
        System.out.println("get front element: "+ dq.getFront());
 
        dq.deletefront();
 
        System.out.println("After delete front element new front become : " + dq.getFront());
    }
    
}
