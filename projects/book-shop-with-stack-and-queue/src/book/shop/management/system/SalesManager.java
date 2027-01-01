/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package book.shop.management.system;

/**
 *
 * @author sayyam
 */
class SalesManager {
    private Stack<Sale> sales;

    public SalesManager() {
        sales = new Stack<Sale>();
    }

    public void addSale(Sale sale) {
        sales.push(sale);
    }

    public Stack<Sale> getSales() {
        return sales;
    }
}
