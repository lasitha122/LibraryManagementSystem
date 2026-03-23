package com.mycompany.library_management_system;

// Magazine class
public class Magazine extends Book {
    public Magazine(String id, String title, String author, String isbn, int quantity) {
        super(id, title, author, isbn, "Magazine", quantity);
    }

    @Override
    public String toString() {
        return "[Magazine] " + super.toString();
    }
}
