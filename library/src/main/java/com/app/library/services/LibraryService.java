package com.app.library.service;

import com.app.library.model.Book;
import com.app.library.model.Member;
import com.app.library.model.BorrowingRecord;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class LibraryService {
    // In-memory storage using ArrayList
    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();
    private List<BorrowingRecord> borrowingRecords = new ArrayList<>();

    // ========================================================================
    // 1. Book Methods (จัดการหนังสือ)
    // ========================================================================

    [cite_start]// Get all books [cite: 886-887]
    public List<Book> getAllBooks() {
        return books;
    }

    [cite_start]// Get a book by ID [cite: 889-894]
    public Optional<Book> getBookById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst();
    }

    [cite_start]// Add a new book [cite: 896-898]
    public void addBook(Book book) {
        books.add(book);
    }

    [cite_start]// Update a book [cite: 900-909]
    public void updateBook(Book updatedBook) {
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            if (book.getId().equals(updatedBook.getId())) {
                books.set(i, updatedBook);
                break;
            }
        }
    }

    [cite_start]// Delete a book by ID [cite: 911-914]
    public void deleteBook(Long id) {
        books.removeIf(book -> book.getId().equals(id));
    }

    // ========================================================================
    // 2. Member Methods (จัดการสมาชิก)
    // ========================================================================

    [cite_start]// Get all members [cite: 917-919]
    public List<Member> getAllMembers() {
        return members;
    }

    [cite_start]// Get a member by ID [cite: 921-925]
    public Optional<Member> getMemberById(Long id) {
        return members.stream()
                .filter(member -> member.getId().equals(id))
                .findFirst();
    }

    [cite_start]// Add a new member [cite: 928-930]
    public void addMember(Member member) {
        members.add(member);
    }

    [cite_start]// Update a member [cite: 932-940]
    public void updateMember(Member updatedMember) {
        for (int i = 0; i < members.size(); i++) {
            Member member = members.get(i);
            if (member.getId().equals(updatedMember.getId())) {
                members.set(i, updatedMember);
                break;
            }
        }
    }

    [cite_start]// Delete a member by ID [cite: 942-945]
    public void deleteMember(Long id) {
        members.removeIf(member -> member.getId().equals(id));
    }

    // ========================================================================
    // 3. BorrowingRecord Methods (จัดการการยืม-คืน)
    // ========================================================================

    [cite_start]// Get all borrowing records [cite: 948-950]
    public List<BorrowingRecord> getAllBorrowingRecords() {
        return borrowingRecords;
    }

    // Borrow a book (create a new borrowing record)
    public void borrowBook(BorrowingRecord record) {
        [cite_start]// Set borrow date and due date (e.g., due date = borrow date + 14 days) [cite: 954-955]
        record.setBorrowDate(LocalDate.now());
        record.setDueDate(LocalDate.now().plusDays(14));
        
        borrowingRecords.add(record);

        [cite_start]// Decrease the available copies of the book [cite: 959-961]
        // ต้องหา object Book ตัวจริงจาก list เพื่ออัปเดตค่า
        Book bookInDb = getBookById(record.getBook().getId()).orElse(null);
        if (bookInDb != null) {
             bookInDb.setAvailableCopies(bookInDb.getAvailableCopies() - 1);
        }
    }

    // Return a book (update the borrowing record with the return date)
    public void returnBook(Long recordId, LocalDate returnDate) {
        for (BorrowingRecord record : borrowingRecords) {
            if (record.getId().equals(recordId)) {
                record.setReturnDate(returnDate);

                [cite_start]// Increase the available copies of the book [cite: 970-972]
                Book bookInDb = getBookById(record.getBook().getId()).orElse(null);
                if (bookInDb != null) {
                    bookInDb.setAvailableCopies(bookInDb.getAvailableCopies() + 1);
                }
                break;
            }
        }
    }
}