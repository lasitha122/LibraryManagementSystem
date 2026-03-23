package com.mycompany.library_management_system;

// Factory class to create book instances
public class BookFactory {

    // Create a book based on type
    public static Book createBook(String type, String id, String title, String author, String isbn, int quantity) {
        if (type == null) {
            throw new IllegalArgumentException("Book type cannot be null.");
        }

        switch (type.toUpperCase()) {
            case "TEXTBOOK":
                return new TextBook(id, title, author, isbn, quantity);
            case "MAGAZINE":
                return new Magazine(id, title, author, isbn, quantity);
            default:
                throw new IllegalArgumentException("Unknown book type: " + type);
        }
    }
}
