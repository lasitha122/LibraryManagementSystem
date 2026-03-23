package com.mycompany.library_management_system;

import java.util.List;

// Singleton Facade to manage library services
public class LibraryManager {

    private static LibraryManager instance;
    private BookService bookService;
    private MemberService memberService;
    private BorrowingService borrowingService;

    private LibraryManager() {
        bookService = new BookService();
        memberService = new MemberService();
        borrowingService = new BorrowingService(bookService, memberService);
    }

    public static synchronized LibraryManager getInstance() {
        if (instance == null) {
            instance = new LibraryManager();
        }
        return instance;
    }

    // Book Management
    public void addBook(String type, String id, String title, String author, String isbn, String category,
            int quantity) {
        try {
            Book newBook = BookFactory.createBook(type, id, title, author, isbn, quantity);
            newBook.setCategory(category); // Category might be distinct from type
            bookService.addBook(newBook);
        } catch (IllegalArgumentException e) {
            System.out.println("Error adding book: " + e.getMessage());
        }
    }

    public void listBooks() {
        List<Book> books = bookService.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        System.out.println("\n--- Library Books ---");
        for (Book book : books) {
            System.out.println(book);
        }
        System.out.println("---------------------");
    }

    public void deleteBook(String id) {
        bookService.deleteBook(id);
    }

    public void updateBook(String id, String title, String author, String isbn, String category, int quantity) {
        bookService.updateBook(id, title, author, isbn, category, quantity);
    }

    public List<Book> searchBooks(String query) {
        return bookService.searchBooks(query);
    }

    // Member Management
    public void registerMember(String id, String name, String contact, String address, String email) {
        Member member = new Member(id, name, contact, address, email);
        memberService.registerMember(member);
    }

    public void listMembers() {
        List<Member> members = memberService.getAllMembers();
        if (members.isEmpty()) {
            System.out.println("No registered members.");
            return;
        }
        System.out.println("\n--- Registered Members ---");
        for (Member member : members) {
            System.out.println(member);
        }
        System.out.println("--------------------------");
    }

    // Borrowing Service
    public void borrowBook(String bookId, String memberId) {
        borrowingService.issueBook(bookId, memberId);
    }

    public void returnBook(String bookId, String memberId) {
        borrowingService.returnBook(bookId, memberId);
    }

    public List<Loan> getBorrowedBooksReport() {
        return borrowingService.getActiveLoans();
    }

    public List<Loan> getOverdueBooksReport() {
        return borrowingService.getOverdueBooks();
    }

    public List<Loan> getMemberBorrowingHistory(String memberId) {
        return borrowingService.getBorrowingHistory(memberId);
    }
}
