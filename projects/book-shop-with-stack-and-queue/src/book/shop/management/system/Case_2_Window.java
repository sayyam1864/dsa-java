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
class Case_2_Window extends JFrame {
    private CustomerManager customerManager;

    Case_2_Window(CustomerManager customerManager) {
        this.customerManager = customerManager;

        // New frame
        JFrame frame = new JFrame("Customer Details Form");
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
        panel.setBounds(42, 30, 300, 300);
        panel.setLayout(null);
        panel.setBackground(new Color(255,255,255));
        
        // Labels
        JLabel labelCustomerDetails = new JLabel("Customer Detials");
        labelCustomerDetails.setForeground(new Color(30,171,194));
        labelCustomerDetails.setBounds(40, -120, 300, 300);
        labelCustomerDetails.setFont(new Font("Verdana",Font.BOLD,20));
        
        JLabel labelCustomerName = new JLabel("Customer Name:");
        labelCustomerName.setForeground(Color.black);
        labelCustomerName.setBounds(20, -40, 300, 300);
        labelCustomerName.setFont(new Font("Verdana",Font.PLAIN,16));
        
        JLabel labelBalance = new JLabel("Balance:");
        labelBalance.setForeground(Color.black);
        labelBalance.setBounds(20, 0, 300, 300);
        labelBalance.setFont(new Font("Verdana",Font.PLAIN,16));

        // Text fields
        JTextField textCustomerName = new JTextField();
        textCustomerName.setLayout(null);
        textCustomerName.setBounds(170, 100, 100, 30);
        JTextField textBalance = new JTextField();
        textBalance.setLayout(null);
        textBalance.setBounds(170, 140, 100, 30);

        // Button
        JButton button = new JButton("Add");
        button.setFont(new Font("Comic sans", Font.BOLD, 12));
        button.setForeground(Color.white);
        button.setFocusable(false);
        button.setBorder(BorderFactory.createEtchedBorder());
        button.setLayout(null);
        button.setBounds(100, 230, 80, 30);
        button.setBackground(new Color(30,171,194));

        // Add action listener to the button
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String customerName = textCustomerName.getText();
                    double balance = Double.parseDouble(textBalance.getText());

                    // Display the entered details
                    JOptionPane.showMessageDialog(frame, "Customer Name: " + customerName
                            + "\nBalance: " + balance);

                    customerManager.addCustomer(new Customer(customerName, balance));

                    // Disposes the frame
                    frame.dispose();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid input. Please enter a valid number for balance.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Adds components to the frame
        frame.add(panel);
        panel.add(labelCustomerDetails);
        panel.add(labelCustomerName);
        panel.add(textCustomerName);
        panel.add(labelBalance);
        panel.add(textBalance);
        panel.add(button);

        // Makes the frame visible
        frame.setVisible(true);
    }
}
