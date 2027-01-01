/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package book.shop.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/**
 *
 * @author sayyam
 */
class Case_3_Window extends JFrame {
    private Stack<Book> books;
    private Que<Customer> customers;
    private SalesManager salesManager;

    Case_3_Window(Stack<Book> books, Que<Customer> customers, SalesManager salesManager) {
        this.books = books;
        this.customers = customers;
        this.salesManager = salesManager;

        // New frame
        JFrame frame = new JFrame("Sell Book Form");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setResizable(false);
        frame.setSize(400, 400);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(30,171,194));
        frame.setLocationRelativeTo(null);
        
        //Add image
        ImageIcon image = new ImageIcon("D:\\COMSATS\\Sem_3\\OOP\\files\\logo.jpeg");
        frame.setIconImage(image.getImage());
        
        //Panel
        JPanel panel = new JPanel();
        panel.setBounds(42, 30, 300, 300);
        panel.setLayout(null);
        panel.setBackground(new Color(255,255,255));
        

        // Labels
        JLabel labelSell = new JLabel("Sell Detials");
        labelSell.setForeground(new Color(30,171,194));
        labelSell.setBounds(90, -120, 300, 300);
        labelSell.setFont(new Font("Verdana",Font.BOLD,20));
        
        JLabel labelCustomerName = new JLabel("Customer Name:");
        labelCustomerName.setForeground(Color.black);
        labelCustomerName.setBounds(10, -70, 300, 300);
        labelCustomerName.setFont(new Font("Verdana",Font.PLAIN,18));
        
        JLabel labelBookName = new JLabel("Book Name:");
        labelBookName.setForeground(Color.black);
        labelBookName.setBounds(10, -10, 300, 300);
        labelBookName.setFont(new Font("Verdana",Font.PLAIN,18));

        // Text fields
        JTextField textCustomerName = new JTextField();
        textCustomerName.setLayout(null);
        textCustomerName.setBounds(180, 70, 100, 30);
        JTextField textBookName = new JTextField();
        textBookName.setLayout(null);
        textBookName.setBounds(180, 130, 100, 30);

        // Button
        JButton button = new JButton("Sell");
        button.setFont(new Font("Comic sans", Font.BOLD, 12));
        button.setForeground(Color.white);
        button.setFocusable(false);
        button.setBorder(BorderFactory.createEtchedBorder());
        button.setBackground(new Color(30,171,194));
        button.setBounds(100, 200, 80, 30);

        // Add action listener to the button
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String customerName = textCustomerName.getText();
                String bookName = textBookName.getText();

                Customer customer = findCustomerByName(customers, customerName);
                Book book = findBookByName(bookName);

                if (customer == null) {
                    JOptionPane.showMessageDialog(frame, "Customer not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (book == null) {
                    JOptionPane.showMessageDialog(frame, "Book not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (customer.getBalance() < book.getPrice()) {
                    JOptionPane.showMessageDialog(frame, "Insufficient balance.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (book.getStock() <= 0) {
                    JOptionPane.showMessageDialog(frame, "Book out of stock.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Deducts balance from customer and update stock of the book
                customer.deductBalance(book.getPrice());
                book.sell();

                // Records the sale in SalesManager
                salesManager.addSale(new Sale(customer.getName(), book.getName(), book.getPrice()));

                JOptionPane.showMessageDialog(frame, "Book sold successfully.\n" + book + "\n" + customer);

                // Disposes the frame
                frame.dispose();
            }
        });

        // Add components to the frame
        frame.add(panel);
        panel.add(labelSell);
        panel.add(labelCustomerName);
        panel.add(textCustomerName);
        panel.add(labelBookName);
        panel.add(textBookName);
        panel.add(button);

        // Makes the frame visible
        frame.setVisible(true);
    }

    public Customer findCustomerByName(Que<Customer> queue, String name) {
        java.util.Iterator<Customer> iterator = queue.iterator();
        while (iterator.hasNext()) {
            Customer customer = iterator.next();
            if (customer.getName().equalsIgnoreCase(name)) {
                return customer;
            }
        }
        return null;
    }


     public Book findBookByName(String name) {
        java.util.Iterator<Book> iterator = books.iterator();
        while (iterator.hasNext()) {
            Book book = iterator.next();
            if (book.getName().equalsIgnoreCase(name)) {
                return book;
            }
        }
        return null;
    }
}