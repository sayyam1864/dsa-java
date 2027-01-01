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
class BookShop implements ActionListener{

    JButton button;
    int choice;
    JTextField text;
    BookManager bookManager;
    CustomerManager customerManager;
    SalesManager salesManager;

    public BookShop() {
        
        bookManager = new BookManager();
        customerManager = new CustomerManager();
        salesManager = new SalesManager();
        
        //Main frame
        JFrame frame1 = new JFrame();
        frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame1.setSize(420, 420);
        frame1.setResizable(false);
        frame1.setLocationRelativeTo(null);
        frame1.setLayout(null);
        frame1.getContentPane().setBackground(new Color(30,171,194));
        frame1.setTitle("Book Shop Management System");
        
        //Add image
        ImageIcon image = new ImageIcon("D:\\COMSATS\\Sem_3\\OOP\\files\\logo.jpeg");
        frame1.setIconImage(image.getImage());
        
        
        //Panel
        JPanel panel = new JPanel();
        panel.setBounds(45, 30, 320, 320);
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);
        
        //Label
        JLabel label = new JLabel("Menu");
        label.setForeground(new Color(30,171,194));
        label.setBounds(125, -65, 300, 200);
        label.setFont(new Font("Verdana",Font.BOLD,18));
        
        JLabel label1 = new JLabel("Enter 1 to add new book details.");
        label1.setForeground(Color.black);
        label1.setBounds(50, -20, 300, 200);
        label1.setFont(new Font("Verdana",Font.PLAIN,14));
        
        JLabel label2 = new JLabel("Enter 2 to add customer details.");
        label2.setForeground(Color.black);
        label2.setBounds(50, -20, 250, 250);
        label2.setFont(new Font("Verdana",Font.PLAIN,14));
        
        JLabel label3 = new JLabel("Enter 3 to sell book.");
        label3.setForeground(Color.black);
        label3.setBounds(50, -20, 300, 300);
        label3.setFont(new Font("Verdana",Font.PLAIN,14));
        
        JLabel label4 = new JLabel("Enter 4 to save the data. ");
        label4.setForeground(Color.black);
        label4.setBounds(50, -20, 350, 350);
        label4.setFont(new Font("Verdana",Font.PLAIN,14));
        
        JLabel label5 = new JLabel("Enter 5 to load and display the data.");
        label5.setForeground(Color.black);
        label5.setBounds(50, -20, 400, 400);
        label5.setFont(new Font("Verdana",Font.PLAIN,14));
        
        //Text Field
        text = new JTextField();
        text.setLayout(null);
        text.setBounds(120, 210, 80, 25);
        
        //Button
        button = new JButton();
        button.setText("Enter");
        button.setForeground(Color.white);
        button.setFont(new Font("Comic sans",Font.BOLD,12));
        button.setFocusable(false);
        button.addActionListener(this);
        button.setBorder(BorderFactory.createEtchedBorder());
        button.setLayout(null);
        button.setBounds(120, 250, 80, 30);
        button.setBackground(new Color(30,171,194));
        
        
        
        frame1.add(panel);
        panel.add(label);
        panel.add(label1);
        panel.add(label2);
        panel.add(label3);
        panel.add(label4);
        panel.add(label5);
        panel.add(text);
        panel.add(button);

        frame1.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        if(e.getSource() == button){
            choice = Integer.parseInt(text.getText().trim());
            try{
                switch(choice){
                  case 1:
                  new Case_1_Window(bookManager);
                break;
                case 2:
                 new Case_2_Window(customerManager);
                  break;
                case 3:
                 new Case_3_Window(bookManager.getBooks(), customerManager.getCustomers(), salesManager);
                 break;
                case 4:
                 new Case_4_Window(bookManager, customerManager, salesManager);
                 break;
                case 5:
                 Case_5_Window w5 = new Case_5_Window();
                 break;
                default:
                 JOptionPane.showMessageDialog(null, "Invalid input! Try again.","",JOptionPane.ERROR_MESSAGE);
                 break;
                }
            }catch(Exception es){
                es.printStackTrace();
            }
        }
    }
    
    
}