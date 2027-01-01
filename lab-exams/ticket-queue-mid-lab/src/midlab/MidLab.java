/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package midlab;

import java.util.Scanner;

/**
 *
 * @author sayyam
 */
public class MidLab {

    public static void main(String[] args) {
        

        int ch;
        int ter = 0;
        int id;
        String name;
        double price;
        Q q = new Q();
        while(ter == 0){
            System.out.println("Enter 1 to add customer details."
                    + "\nEnter 2 to show the total number of tickets sold."
                    + "\nEnter 3 to show the total revenue of the sold tickets."
                    + "\nEnter 4 to show the details of the customer with even ticket numbers."
                    + "\nEnter 0 to terminate program. \n");
            Scanner input = new Scanner(System.in);
            ch = input.nextInt();

            switch(ch){
                case 1:                   
                    System.out.println("Enter customer name: ");
                    input.nextLine();
                    name = input.nextLine();
                            
                    System.out.println("Enter customer id: ");
                    id = input.nextInt();
                    System.out.println("Enter ticket price: ");
                    price = input.nextDouble();
                    Ticket t = new Ticket(id,name,price);
                    q.enqueue(t);
                    break;

                case 2:

                    System.out.println("Total number of tickets sold are: " + q.getSize());     
                    break;

                case 3:
                    double total;
                    total = q.getSize()*20;
                    System.out.println("Total revenue from the sold tickets is: " + total);
                    break;
                    
                case 4:
                   q.traverse();
                   break;

                case 0:
                    ter = 1;
                    break;

                default:
                    System.out.println("Invalid Input!");
                    break;
            }
        }
    }
    
}
