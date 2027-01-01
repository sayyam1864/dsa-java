/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package book.shop.management.system;

/**
 *
 * @author sayyam
 */
class Book {
    private String name;
    private String author;
    private double price;
    private int stock;

    public Book(String name, String author, double price, int stock) {
        this.name = name;
        this.author = author;
        this.price = price;
        this.stock = stock;
    }
    
    public String getName() {
        return name;
    }
    
    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void sell() {
        stock--;
    }

    @Override
    public String toString() {
        return "Book Name: " + name + ", Author: " + author + ", Price: " + price + ", Stock: " + stock;
    }
}

