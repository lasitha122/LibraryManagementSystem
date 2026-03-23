package com.mycompany.library_management_system;

public class Loan {
    private String bookId;
    private String memberId;
    private String borrowDate;
    private String dueDate;
    private String returnDate;
    private boolean isActive;

    public Loan(String bookId, String memberId, String borrowDate, String dueDate) {
        this.bookId = bookId;
        this.memberId = memberId;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.isActive = true;
    }

    public String getBookId() {
        return bookId;
    }

    public String getMemberId() {
        return memberId;
    }

    public String getBorrowDate() {
        return borrowDate;
    }

    public String getDueDate() {
        return dueDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    @Override
    public String toString() {
        return "BookID: " + bookId + ", MemberID: " + memberId +
                ", Borrowed: " + borrowDate + ", Due: " + dueDate +
                (isActive ? " (Active)" : ", Returned: " + returnDate);
    }
}
