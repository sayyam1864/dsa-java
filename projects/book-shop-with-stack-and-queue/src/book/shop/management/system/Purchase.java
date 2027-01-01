/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package book.shop.management.system;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author sayyam
 */
public class Purchase{
    
    private String bookTitle;
    private String customerName;
    private double price;
    private LocalDateTime dateTime;

    public Purchase(String bookTitle, String customerName, double price) {
        this.bookTitle = bookTitle;
        this.customerName = customerName;
        this.price = price;
        this.dateTime = LocalDateTime.now();
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return "Book: " + bookTitle + ", Customer: " + customerName + ", Price: $" + price + ", Date: " + dateTime.format(formatter);
    }
}
