/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package book.shop.management.system;

/**
 *
 * @author sayyam
 */
class BookManager {
    private Stack<Book> books;

    public BookManager() {
        books = new Stack<Book>();
    }

    public Stack<Book> getBooks() {
        return books;
    }

    public void addBook(Book book) {
        books.push(book);
    }
}
