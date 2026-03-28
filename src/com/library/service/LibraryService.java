package com.library.service;

import com.library.model.Book;
import com.library.model.Member;
import java.util.*;

public class LibraryService {
    private Map<String, Book> books;
    private Map<String, Member> members;

    public LibraryService() {
        books = new HashMap<>();
        members = new HashMap<>();
    }

    // Book Management
    public boolean addBook(Book book) {
        if (books.containsKey(book.getBookId())) {
            return false;
        }
        books.put(book.getBookId(), book);
        return true;
    }

    public boolean removeBook(String bookId) {
        return books.remove(bookId) != null;
    }

    public Book findBook(String bookId) {
        return books.get(bookId);
    }

    public Book findBookByTitle(String title) {
        for (Book book : books.values()) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }

    public boolean updateBookQuantity(String bookId, int newQuantity) {
        Book book = books.get(bookId);
        if (book != null && newQuantity >= 0) {
            int difference = newQuantity - book.getQuantity();
            book.setQuantity(newQuantity);
            book.setAvailableQuantity(book.getAvailableQuantity() + difference);
            return true;
        }
        return false;
    }

    // Member Management
    public boolean addMember(Member member) {
        if (members.containsKey(member.getMemberId())) {
            return false;
        }
        members.put(member.getMemberId(), member);
        return true;
    }

    public boolean removeMember(String memberId) {
        Member member = members.get(memberId);
        if (member != null && member.getBorrowedBooksCount() == 0) {
            return members.remove(memberId) != null;
        }
        return false;
    }

    public Member findMember(String memberId) {
        return members.get(memberId);
    }

    public Member findMemberByName(String name) {
        for (Member member : members.values()) {
            if (member.getName().equalsIgnoreCase(name)) {
                return member;
            }
        }
        return null;
    }

    public List<Member> getAllMembers() {
        return new ArrayList<>(members.values());
    }

    public boolean issueBook(String bookId, String memberId) {
        Book book = books.get(bookId);
        Member member = members.get(memberId);

        if (book == null || member == null) {
            return false;
        }

        if (book.issueBook()) {
            member.borrowBook(bookId);
            return true;
        }
        return false;
    }

    public boolean returnBook(String bookId, String memberId) {
        Book book = books.get(bookId);
        Member member = members.get(memberId);

        if (book == null || member == null) {
            return false;
        }

        if (member.returnBook(bookId)) {
            book.returnBook();
            return true;
        }
        return false;
    }

    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }

        System.out.println("\n=== All Books ===");
        for (Book book : books.values()) {
            System.out.println(book);
        }
    }

    public void displayAllMembers() {
        if (members.isEmpty()) {
            System.out.println("No members registered.");
            return;
        }

        System.out.println("\n=== All Members ===");
        for (Member member : members.values()) {
            System.out.println(member);
        }
    }
}