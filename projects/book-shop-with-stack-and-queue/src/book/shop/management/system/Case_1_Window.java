/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package book.shop.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

/**
 *
 * @author sayyam
 */
class Case_1_Window extends JFrame {
    private BookManager bookManager;

    Case_1_Window(BookManager bookManager) {
        this.bookManager = bookManager;

        // Frame
        JFrame frame = new JFrame("Book Details Form");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 400);
        frame.setResizable(false);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(30,171,194));
        frame.setLocationRelativeTo(null);
        
        //Add image
        ImageIcon image = new ImageIcon("D:\\COMSATS\\Sem_3\\OOP\\files\\logo.jpeg");
        frame.setIconImage(image.getImage());
        
        //Panel
        JPanel panel = new JPanel();
        panel.setBounds(40, 30, 300, 300);
        panel.setLayout(null);
        panel.setBackground(new Color(255,255,255));
        
        // Labels
        JLabel labelBookDetails = new JLabel("Book Detials");
        labelBookDetails.setForeground(new Color(30,171,194));
        labelBookDetails.setBounds(70, -130, 300, 300);
        labelBookDetails.setFont(new Font("Verdana",Font.BOLD,20));
        
        JLabel labelBookName = new JLabel("Book Name:");
        labelBookName.setForeground(Color.black);
        labelBookName.setBounds(20, -80, 300, 300);
        labelBookName.setFont(new Font("Verdana",Font.PLAIN,18));
        
        JLabel labelAuthor = new JLabel("Author:");
        labelAuthor.setForeground(Color.black);
        labelAuthor.setBounds(20, -40, 300, 300);
        labelAuthor.setFont(new Font("Verdana",Font.PLAIN,18));
        
        JLabel labelPrice = new JLabel("Price:");
        labelPrice.setForeground(Color.black);
        labelPrice.setBounds(20, 0, 300, 300);
        labelPrice.setFont(new Font("Verdana",Font.PLAIN,18));
        
        JLabel labelStock = new JLabel("Stock:");
        labelStock.setForeground(Color.black);
        labelStock.setBounds(20, 40, 300, 300);
        labelStock.setFont(new Font("Verdana",Font.PLAIN,18));

        // Text fields
        JTextField textBookName = new JTextField();
        textBookName.setLayout(null);
        textBookName.setBounds(140, 60, 120, 30);
        
        JTextField textAuthor = new JTextField();
        textAuthor.setLayout(null);
        textAuthor.setBounds(140, 100, 120, 30);
        
        JTextField textPrice = new JTextField();
        textPrice.setLayout(null);
        textPrice.setBounds(140, 140, 120, 30);
        
        JTextField textStock = new JTextField();
        textStock.setLayout(null);
        textStock.setBounds(140, 180, 120, 30);

        // Button
        JButton button = new JButton("Add");
        button.setFont(new Font("Comic sans", Font.BOLD, 12));
        button.setForeground(Color.white);
        button.setFocusable(false);
        button.setBorder(BorderFactory.createEtchedBorder());
        button.setLayout(null);
        button.setBounds(110, 240, 80, 30);
        button.setBackground(new Color(30,171,194));

        // Action listener
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String bookName = textBookName.getText();
                    String author = textAuthor.getText();
                    double price = Double.parseDouble(textPrice.getText().trim());
                    int stock = Integer.parseInt(textStock.getText().trim());

                    // Display the entered details
                    JOptionPane.showMessageDialog(frame, "Book Name: " + bookName
                            + "\nAuthor: " + author
                            + "\nPrice: " + price
                            + "\nStock: " + stock);

                    bookManager.addBook(new Book(bookName, author, price, stock));

                    // Disposes the frame
                    frame.dispose();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid input. Please enter valid numbers for price and stock.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Adding components to the frame
        frame.add(panel);
        panel.add(labelBookDetails);
        panel.add(labelBookName);
        panel.add(textBookName);
        panel.add(labelAuthor);
        panel.add(textAuthor);
        panel.add(labelPrice);
        panel.add(textPrice);
        panel.add(labelStock);
        panel.add(textStock);
        panel.add(button);

        // Makes the frame visible
        frame.setVisible(true);
    }
}