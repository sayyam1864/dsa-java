/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package book.shop.management.system;

/**
 *
 * @author sayyam
 */
public class Sale {
    private String customerName;
    private String bookName;
    private double price;

    public Sale(String customerName, String bookName, double price) {
        this.customerName = customerName;
        this.bookName = bookName;
        this.price = price;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getBookName() {
        return bookName;
    }

    public double getPrice() {
        return price;
    }
}  