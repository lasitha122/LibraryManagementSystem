package com.mycompany.library_management_system;

import java.util.Scanner;
import java.util.List;

// Main class for Library Management System
public class Library_Management_System {

    public static void main(String[] args) {
        // Get singleton instance
        LibraryManager manager = LibraryManager.getInstance();
        Scanner scanner = new Scanner(System.in);
        int choice;

        System.out.println("Welcome to the Library Management System");

        do {
            System.out.println("\n =========================================");
            System.out.println("\n        Library Management System");
            System.out.println("\n =========================================");
            System.out.println("              1 - Add Book");
            System.out.println("              2 - List Books");
            System.out.println("              3 - Register Member");
            System.out.println("              4 - List Members");
            System.out.println("              5 - Borrow Book");
            System.out.println("              6 - Return Book");
            System.out.println("              7 - Search Books");
            System.out.println("              8 - Borrowed Books Report");
            System.out.println("              9 - Overdue Books Report");
            System.out.println("              10 - Member Borrowing History");
            System.out.println("              0 - Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                choice = -1;
            }

            switch (choice) {
                case 1:
                    addBook(manager, scanner);
                    break;
                case 2:
                    manager.listBooks();
                    break;
                case 3:
                    registerMember(manager, scanner);
                    break;
                case 4:
                    manager.listMembers();
                    break;
                case 5:
                    borrowBook(manager, scanner);
                    break;
                case 6:
                    returnBook(manager, scanner);
                    break;
                case 7:
                    searchBooks(manager, scanner);
                    break;
                case 8:
                    generateBorrowedBooksReport(manager);
                    break;
                case 9:
                    generateOverdueBooksReport(manager);
                    break;
                case 10:
                    generateMemberHistoryReport(manager, scanner);
                    break;
                case 0:
                    System.out.println("Exiting system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void addBook(LibraryManager manager, Scanner scanner) {
        System.out.println("\n--- Add New Book ---");
        System.out.print("Enter Type (TEXTBOOK / MAGAZINE): ");
        String type = scanner.nextLine();
        System.out.print("Enter Book ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Author: ");
        String author = scanner.nextLine();
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Enter Category: ");
        String category = scanner.nextLine();

        int quantity = 0;
        try {
            System.out.print("Enter Quantity: ");
            quantity = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid quantity. Defaulting to 1.");
            quantity = 1;
        }

        manager.addBook(type, id, title, author, isbn, category, quantity);
    }

    private static void registerMember(LibraryManager manager, Scanner scanner) {
        System.out.println("\n--- Register Member ---");
        System.out.print("Enter Member ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Contact: ");
        String contact = scanner.nextLine();
        System.out.print("Enter Address: ");
        String address = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        manager.registerMember(id, name, contact, address, email);
    }

    private static void borrowBook(LibraryManager manager, Scanner scanner) {
        System.out.print("Enter Book ID to borrow: ");
        String bookId = scanner.nextLine();
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine();
        manager.borrowBook(bookId, memberId);
    }

    private static void returnBook(LibraryManager manager, Scanner scanner) {
        System.out.print("Enter Book ID to return: ");
        String bookId = scanner.nextLine();
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine();
        manager.returnBook(bookId, memberId);
    }

    private static void searchBooks(LibraryManager manager, Scanner scanner) {
        System.out.print("Enter search query (Title/Author/ISBN): ");
        String query = scanner.nextLine();
        List<Book> results = manager.searchBooks(query);
        if (results.isEmpty()) {
            System.out.println("No matching books found.");
        } else {
            System.out.println("\n--- Search Results ---");
            for (Book book : results) {
                System.out.println(book);
            }
        }
    }

    private static void generateBorrowedBooksReport(LibraryManager manager) {
        List<Loan> loans = manager.getBorrowedBooksReport();
        if (loans.isEmpty()) {
            System.out.println("No currently borrowed books.");
        } else {
            System.out.println("\n--- Borrowed Books Report ---");
            for (Loan loan : loans) {
                System.out.println(loan);
            }
        }
    }

    private static void generateOverdueBooksReport(LibraryManager manager) {
        List<Loan> loans = manager.getOverdueBooksReport();
        if (loans.isEmpty()) {
            System.out.println("No overdue books.");
        } else {
            System.out.println("\n--- Overdue Books Report ---");
            for (Loan loan : loans) {
                System.out.println(loan);
            }
        }
    }

    private static void generateMemberHistoryReport(LibraryManager manager, Scanner scanner) {
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine();
        List<Loan> history = manager.getMemberBorrowingHistory(memberId);
        if (history.isEmpty()) {
            System.out.println("No borrowing history for this member.");
        } else {
            System.out.println("\n--- Member Borrowing History ---");
            for (Loan loan : history) {
                System.out.println(loan);
            }
        }
    }
}
