/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package queuewll;

/**
 *
 * @author sayyam
 */
public class Books {
    private String bookName;
    private double bookPrice;
    private int bookEdition;
    
    Books(String name, double price,int edition){
        this.bookName = name;
        this.bookPrice = price;
        this.bookEdition = edition;
    }
    
    @Override
    public String toString(){
        return "[Book name is " + this.bookName + ", Book price is " + this.bookPrice + ", Book edition is " + this.bookEdition + "]";
    }
}
