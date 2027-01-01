/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package book.shop.management.system;

import java.io.*;
import javax.swing.JOptionPane;

/**
 *
 * @author sayyam
 */
class Case_4_Window {

    public Case_4_Window(BookManager bookManager, CustomerManager customerManager, SalesManager salesManager) {
        writeBookData(bookManager.getBooks());
        writeCustomerData(customerManager.getCustomers());
        writeSalesData(salesManager.getSales());
    }

    private void writeBookData(Stack<Book> books) {
        try (FileWriter writebook = new FileWriter("D:\\COMSATS\\Sem_4\\Data Structures and Algorithms\\Final_Project\\books.data.txt",true)) {
            java.util.Iterator<Book> iterator = books.iterator();
            while (iterator.hasNext()) {
                Book book = iterator.next();
                writebook.append(book.getName() + ",  " + book.getAuthor() + ",  $" + book.getPrice() + ",  " + book.getStock() + "\n");
            }
            JOptionPane.showMessageDialog(null, "Books data saved successfully.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving books data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void writeCustomerData(Que<Customer> customers) {
        try (FileWriter writecustomer = new FileWriter("D:\\COMSATS\\Sem_4\\Data Structures and Algorithms\\Final_Project\\customers.data.txt",true)) {
            java.util.Iterator<Customer> iterator = customers.iterator();
            while (iterator.hasNext()) {
                Customer customer = iterator.next();
                writecustomer.append(customer.getName() + ",  $" + customer.getBalance() + "\n");
            }
            JOptionPane.showMessageDialog(null, "Customers data saved successfully.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving customers data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void writeSalesData(Stack<Sale> sales) {
        try (FileWriter writesales = new FileWriter("D:\\COMSATS\\Sem_4\\Data Structures and Algorithms\\Final_Project\\sales.data.txt",true)) {
            java.util.Iterator<Sale> iterator = sales.iterator();
            while (iterator.hasNext()) {
                Sale sale = iterator.next();
                writesales.append(sale.getCustomerName() + ",  " + sale.getBookName() + ",  $" + sale.getPrice() + "\n");
            }
            JOptionPane.showMessageDialog(null, "Sales data saved successfully.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving sales data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
