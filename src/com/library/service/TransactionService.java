package com.library.service;

import com.library.model.Transaction;
import java.time.LocalDate;
import java.util.*;

public class TransactionService {
    private Map<String, Transaction> transactions;
    private LibraryService libraryService;
    private int transactionCounter;

    public TransactionService(LibraryService libraryService) {
        this.libraryService = libraryService;
        this.transactions = new HashMap<>();
        this.transactionCounter = 1;
    }

    public boolean issueBook(String bookId, String memberId, int daysToReturn) {
        // Check if book exists and is available
        if (libraryService.findBook(bookId) == null) {
            System.out.println("Book not found!");
            return false;
        }

        // Check if member exists
        if (libraryService.findMember(memberId) == null) {
            System.out.println("Member not found!");
            return false;
        }

        // Check if book is already issued to someone (we're not checking this for simplicity)

        // Issue the book
        if (libraryService.issueBook(bookId, memberId)) {
            String transactionId = "TRANS" + transactionCounter++;
            LocalDate issueDate = LocalDate.now();
            LocalDate dueDate = issueDate.plusDays(daysToReturn);

            Transaction transaction = new Transaction(transactionId, bookId, memberId, issueDate, dueDate);
            transactions.put(transactionId, transaction);
            System.out.println("Book issued successfully! Transaction ID: " + transactionId);
            return true;
        }

        System.out.println("Failed to issue book. Book might not be available.");
        return false;
    }

    public boolean returnBook(String bookId, String memberId) {
        // Find active transaction
        Transaction activeTransaction = findActiveTransaction(bookId, memberId);

        if (activeTransaction == null) {
            System.out.println("No active transaction found for this book and member.");
            return false;
        }

        if (libraryService.returnBook(bookId, memberId)) {
            activeTransaction.setReturnDate(LocalDate.now());
            activeTransaction.setStatus("RETURNED");

            if (activeTransaction.isOverdue()) {
                long overdueDays = activeTransaction.getOverdueDays();
                System.out.println("Book returned with " + overdueDays + " days overdue!");
                System.out.println("Fine amount: ₹" + (overdueDays * 10));
            } else {
                System.out.println("Book returned successfully on time!");
            }
            return true;
        }

        return false;
    }

    private Transaction findActiveTransaction(String bookId, String memberId) {
        for (Transaction transaction : transactions.values()) {
            if (transaction.getBookId().equals(bookId) &&
                    transaction.getMemberId().equals(memberId) &&
                    transaction.getStatus().equals("ISSUED")) {
                return transaction;
            }
        }
        return null;
    }

    public void displayAllTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("\n=== All Transactions ===");
        for (Transaction transaction : transactions.values()) {
            System.out.println(transaction);
        }
    }

    public void displayMemberTransactions(String memberId) {
        boolean found = false;
        System.out.println("\n=== Transactions for Member: " + memberId + " ===");
        for (Transaction transaction : transactions.values()) {
            if (transaction.getMemberId().equals(memberId)) {
                System.out.println(transaction);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No transactions found for this member.");
        }
    }

    public void displayOverdueBooks() {
        boolean found = false;
        System.out.println("\n=== Overdue Books ===");
        for (Transaction transaction : transactions.values()) {
            if (transaction.isOverdue() && transaction.getStatus().equals("ISSUED")) {
                System.out.println(transaction);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No overdue books found.");
        }
    }
}