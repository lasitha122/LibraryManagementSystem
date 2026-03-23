package com.mycompany.library_management_system;

// Test driver for the library system
public class LibrarySystemTest {

    public static void main(String[] args) {
        System.out.println("--- Starting Library System Verification ---");

        // Get instance
        LibraryManager manager = LibraryManager.getInstance();
        System.out.println("Manager instance obtained.");

        // Add books
        System.out.println("\n--- Test: Adding Books ---");
        manager.addBook("TEXTBOOK", "TB001", "Java", "Deshan", "12345", "Education", 2);
        manager.addBook("MAGAZINE", "MG001", "Tech", "Nimesh", "67890", "Tech", 1);
        // Invalid type test
        manager.addBook("COMIC", "CM001", "Batman", "Bob Kane", "00000", "Comic", 1);

        // Register Member
        System.out.println("\n--- Test: Register Member ---");
        manager.registerMember("U123", "Nimesh", "0771234567", "Colombo", "nimesh@example.com");

        // List books
        System.out.println("\n--- Test: List Books (Initial) ---");
        manager.listBooks();

        // Borrow book with non-registered member
        System.out.println("\n--- Test: Borrow Book TB001 with Unregistered Member ---");
        manager.borrowBook("TB001", "U999");

        // Borrow book
        System.out.println("\n--- Test: Borrow Book TB001 ---");
        manager.borrowBook("TB001", "U123");

        // Borrow again (should work if usage is correct but same book to same user
        // might be allowed or check quantity)
        // With quantity 2, another user could borrow it.
        // Let's register another user
        manager.registerMember("U124", "Kasun", "0779876543", "Kandy", "kasun@example.com");

        System.out.println("\n--- Test: Borrow Book TB001 by another user ---");
        manager.borrowBook("TB001", "U124");

        // Third borrow should fail (out of stock)
        System.out.println("\n--- Test: Borrow Book TB001 (Out of Stock) ---");
        manager.borrowBook("TB001", "U123");

        // Check status
        System.out.println("\n--- Test: List Books (After Borrow) ---");
        manager.listBooks();

        // Return book
        System.out.println("\n--- Test: Return Book TB001 ---");
        manager.returnBook("TB001", "U123");

        // Return again (should fail)
        System.out.println("\n--- Test: Return Book TB001 Again ---");
        manager.returnBook("TB001", "U123");

        // Final status
        System.out.println("\n--- Test: List Books (Final) ---");
        manager.listBooks();

        System.out.println("\n--- Verification Completed ---");
    }
}
