package com.mycompany.library_management_system;

import java.time.LocalDate;

import java.util.ArrayList;
import java.util.List;

public class BorrowingService {
    private List<Loan> activeLoans;
    private BookService bookService;
    private MemberService memberService;

    public BorrowingService(BookService bookService,
            MemberService memberService) {
        this.bookService = bookService;
        this.memberService = memberService;
        this.activeLoans = new ArrayList<>();
    }

    public void issueBook(String bookId, String memberId) {
        if (memberService.findMemberById(memberId) == null) {
            System.out.println("Error: Member not found. You must register before borrowing.");
            return;
        }

        Book book = bookService.findBookById(bookId);
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (book.getAvailableQuantity() > 0) {
            book.setAvailableQuantity(book.getAvailableQuantity() - 1);
            String borrowDate = LocalDate.now().toString();
            String dueDate = LocalDate.now().plusDays(14).toString(); // 2 weeks loan
            Loan loan = new Loan(bookId, memberId, borrowDate, dueDate);
            activeLoans.add(loan);
            System.out.println("Book issued successfully. Due Date: " + dueDate);
        } else {
            System.out.println("Book is out of stock.");
        }
    }

    public void returnBook(String bookId, String memberId) {
        Loan loan = findActiveLoan(bookId, memberId);
        if (loan != null) {
            Book book = bookService.findBookById(bookId);
            if (book != null) {
                book.setAvailableQuantity(book.getAvailableQuantity() + 1);
            }

            loan.setActive(false);
            String returnDate = LocalDate.now().toString();
            loan.setReturnDate(returnDate);
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("No active loan found for this book and member.");
        }
    }

    private Loan findActiveLoan(String bookId, String memberId) {
        for (Loan loan : activeLoans) {
            if (loan.isActive() && loan.getBookId().equals(bookId) && loan.getMemberId().equals(memberId)) {
                return loan;
            }
        }
        return null;
    }

    public List<Loan> getBorrowingHistory(String memberId) {
        List<Loan> history = new ArrayList<>();
        for (Loan loan : activeLoans) {
            if (loan.getMemberId().equals(memberId)) {
                history.add(loan);
            }
        }
        return history;
    }

    public List<Loan> getOverdueBooks() {
        List<Loan> overdue = new ArrayList<>();
        LocalDate today = LocalDate.now();
        for (Loan loan : activeLoans) {
            if (loan.isActive()) {
                try {
                    LocalDate dueDate = LocalDate.parse(loan.getDueDate());
                    if (today.isAfter(dueDate)) {
                        overdue.add(loan);
                    }
                } catch (Exception e) {
                    // Ignore parse errors
                }
            }
        }
        return overdue;
    }

    public List<Loan> getActiveLoans() {
        List<Loan> active = new ArrayList<>();
        for (Loan loan : activeLoans) {
            if (loan.isActive()) {
                active.add(loan);
            }
        }
        return active;
    }
}
