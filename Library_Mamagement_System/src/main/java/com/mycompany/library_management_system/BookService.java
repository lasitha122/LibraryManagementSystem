package com.mycompany.library_management_system;

import java.util.ArrayList;
import java.util.List;

public class BookService {
    private List<Book> books;

    public BookService() {
        this.books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully: " + book.getTitle());
    }

    public void updateBook(String id, String newTitle, String newAuthor, String newIsbn, String newCategory,
            int newQuantity) {
        Book book = findBookById(id);
        if (book != null) {
            book.setTitle(newTitle);
            book.setAuthor(newAuthor);
            book.setIsbn(newIsbn);
            book.setCategory(newCategory);
            // Adjust available quantity if total quantity changes
            int quantityDiff = newQuantity - book.getQuantity();
            book.setQuantity(newQuantity);
            book.setAvailableQuantity(book.getAvailableQuantity() + quantityDiff);
            System.out.println("Book updated successfully.");
        } else {
            System.out.println("Book not found for update.");
        }
    }

    public void deleteBook(String id) {
        Book book = findBookById(id);
        if (book != null) {
            books.remove(book);
            System.out.println("Book deleted successfully.");
        } else {
            System.out.println("Book not found for deletion.");
        }
    }

    public Book findBookById(String id) {
        for (Book book : books) {
            if (book.getId().equals(id)) {
                return book;
            }
        }
        return null;
    }

    public List<Book> searchBooks(String query) {
        List<Book> results = new ArrayList<>();
        for (Book book : books) {
            if (book.getTitle().contains(query) ||
                    book.getAuthor().contains(query) ||
                    book.getIsbn().contains(query)) {
                results.add(book);
            }
        }
        return results;
    }

    public List<Book> getAllBooks() {
        return books;
    }
}
