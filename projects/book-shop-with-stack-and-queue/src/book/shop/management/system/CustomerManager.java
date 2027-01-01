/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package book.shop.management.system;

/**
 *
 * @author sayyam
 */
class CustomerManager {
    private Que<Customer> customers;

    public CustomerManager() {
        customers = new Que<>();
    }
    
    public void addCustomer(Customer customer) {
        customers.enqueue(customer);
    }

    public Que<Customer> getCustomers() {
        return customers;
    }
}
