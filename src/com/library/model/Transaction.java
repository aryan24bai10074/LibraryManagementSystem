package com.library.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;

    private String transactionId;
    private String bookId;
    private String memberId;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private String status;

    // Constructor for issue transaction
    public Transaction(String transactionId, String bookId, String memberId, LocalDate issueDate, LocalDate dueDate) {
        this.transactionId = transactionId;
        this.bookId = bookId;
        this.memberId = memberId;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.status = "ISSUED";
        this.returnDate = null;
    }

    // Getters
    public String getTransactionId() { return transactionId; }
    public String getBookId() { return bookId; }
    public String getMemberId() { return memberId; }
    public LocalDate getIssueDate() { return issueDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public String getStatus() { return status; }

    // Setters
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    public void setStatus(String status) { this.status = status; }

    public boolean isOverdue() {
        if (status.equals("RETURNED")) return false;
        return LocalDate.now().isAfter(dueDate);
    }

    public long getOverdueDays() {
        if (!isOverdue()) return 0;
        return LocalDate.now().toEpochDay() - dueDate.toEpochDay();
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String transaction = "Transaction ID: " + transactionId +
                " | Book ID: " + bookId +
                " | Member ID: " + memberId +
                " | Issue: " + issueDate.format(formatter) +
                " | Due: " + dueDate.format(formatter);

        if (returnDate != null) {
            transaction += " | Return: " + returnDate.format(formatter);
        }
        transaction += " | Status: " + status;

        if (isOverdue() && status.equals("ISSUED")) {
            transaction += " | OVERDUE: " + getOverdueDays() + " days";
        }

        return transaction;
    }
}