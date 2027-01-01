/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midlab;

/**
 *
 * @author sayyam
 */
public class Ticket {
    
    private int ticketID;
    private String customerName;
    private double ticketPrice;
    
    Ticket(){
        
    }
    
    Ticket(int id, String name, double price){
        this.ticketID = id;
        this.customerName = name;
        this.ticketPrice = price;
    }
    
    public void setName(String name){
        this.customerName = name;
    }
    
    public void setTicketID(int id){
        this.ticketID = id;
    }
    
    public void setPrice(double price){
        this.ticketPrice = price;
    }
    
    public int getTicketID(){
        return this.ticketID;
    }
    
    public String getName(){
        return this.customerName;
    }
    
    public double getPrice(){
        return this.ticketPrice;
    }
    
    @Override
    public String toString(){
        if(this.ticketID%2 == 0){
            return "Customer name: " + this.customerName + ", Ticket id: " + this.ticketID + ", Ticket price: " + this.ticketPrice + "\n";
        }
        return "No customer available with even ticket id to show.";
    }
}
