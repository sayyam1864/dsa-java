/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package book.shop.management.system;

import java.awt.GridLayout;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 *
 * @author sayyam
 */
class Case_5_Window extends JFrame {

    public Case_5_Window() {
        // Frame setup
        JFrame frame = new JFrame("Load and Display Data");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setResizable(false);
        frame.setLayout(new GridLayout(3, 1));
        frame.setLocationRelativeTo(null);
        
        //Add image
        ImageIcon image = new ImageIcon("D:\\COMSATS\\Sem_3\\OOP\\files\\logo.jpeg");
        frame.setIconImage(image.getImage());

        // Load and display books data
        JTextArea booksTextArea = new JTextArea();
        booksTextArea.setEditable(false);
        JScrollPane booksScrollPane = new JScrollPane(booksTextArea);
        loadBooksData(booksTextArea);

        // Load and display customers data
        JTextArea customersTextArea = new JTextArea();
        customersTextArea.setEditable(false);
        JScrollPane customersScrollPane = new JScrollPane(customersTextArea);
        loadCustomersData(customersTextArea);

        // Load and display sold books data
        JTextArea soldBooksTextArea = new JTextArea();
        soldBooksTextArea.setEditable(false);
        JScrollPane soldBooksScrollPane = new JScrollPane(soldBooksTextArea);
        loadSoldBooksData(soldBooksTextArea);

        // Add components to frame
        frame.add(booksScrollPane);
        frame.add(customersScrollPane);
        frame.add(soldBooksScrollPane);

        // Make the frame visible
        frame.setVisible(true);
    }

    private void loadBooksData(JTextArea textArea) {
        try (BufferedReader reader = new BufferedReader(new FileReader("D:\\COMSATS\\Sem_4\\Data Structures and Algorithms\\Final_Project\\books.data.txt"))) {
            String line;
            textArea.append("Books Detail\nName-Auther-Price-Stock:\n");
            while ((line = reader.readLine()) != null) {
                textArea.append(line + "\n");
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error loading books data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadCustomersData(JTextArea textArea) {
        try (BufferedReader reader = new BufferedReader(new FileReader("D:\\COMSATS\\Sem_4\\Data Structures and Algorithms\\Final_Project\\customers.data.txt"))) {
            String line;
            textArea.append("Customers Detail\nName-Balance:\n");
            while ((line = reader.readLine()) != null) {
                textArea.append(line + "\n");
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error loading customers data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadSoldBooksData(JTextArea textArea) {
        try (BufferedReader reader = new BufferedReader(new FileReader("D:\\COMSATS\\Sem_4\\Data Structures and Algorithms\\Final_Project\\sales.data.txt"))) {
            String line;
            textArea.append("Sold Books Detail\nBuyer-Book-Price:\n");
            while ((line = reader.readLine()) != null) {
                textArea.append(line + "\n");
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error loading sold books data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}