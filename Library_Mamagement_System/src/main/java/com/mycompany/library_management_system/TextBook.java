package com.mycompany.library_management_system;

// TextBook class
public class TextBook extends Book {
    public TextBook(String id, String title, String author, String isbn, int quantity) {
        super(id, title, author, isbn, "TextBook", quantity);
    }

    @Override
    public String toString() {
        return "[TextBook] " + super.toString();
    }
}
