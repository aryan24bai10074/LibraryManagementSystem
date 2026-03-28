package com.library.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Member implements Serializable {
    private static final long serialVersionUID = 1L;

    private String memberId;
    private String name;
    private String email;
    private String phone;
    private List<String> borrowedBooks;

    // Constructor
    public Member(String memberId, String name, String email, String phone) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.borrowedBooks = new ArrayList<>();
    }

    // Getters
    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public List<String> getBorrowedBooks() { return borrowedBooks; }

    // Setters
    public void setMemberId(String memberId) { this.memberId = memberId; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }

    // Business methods
    public void borrowBook(String bookId) {
        borrowedBooks.add(bookId);
    }

    public boolean returnBook(String bookId) {
        return borrowedBooks.remove(bookId);
    }

    public int getBorrowedBooksCount() {
        return borrowedBooks.size();
    }

    @Override
    public String toString() {
        return "Member ID: " + memberId +
                " | Name: " + name +
                " | Email: " + email +
                " | Phone: " + phone +
                " | Books Borrowed: " + borrowedBooks.size();
    }
}