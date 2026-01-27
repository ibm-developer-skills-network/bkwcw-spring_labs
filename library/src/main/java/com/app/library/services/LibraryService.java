package com.app.library.services;

import com.app.library.models.Book;
import com.app.library.models.BorrowingRecord;
import com.app.library.models.Member;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class LibraryService {

    private Map<Long, Book> books = new HashMap<>();
    private Map<Long, Member> members = new HashMap<>();
    private Map<Long, BorrowingRecord> records = new HashMap<>();

    private long bookIdCounter = 1;
    private long memberIdCounter = 1;
    private long recordIdCounter = 1;

    // ================= BOOK =================

    public Collection<Book> getAllBooks() {
        return books.values();
    }

    public Book getBookById(Long id) {
        return books.get(id);
    }

    public Book addBook(Book book) {
        book.setId(bookIdCounter++);
        books.put(book.getId(), book);
        return book;
    }

    public Book updateBook(Long id, Book book) {
        if (!books.containsKey(id)) return null;
        book.setId(id);
        books.put(id, book);
        return book;
    }

    public boolean deleteBook(Long id) {
        return books.remove(id) != null;
    }

    // ================= MEMBER =================

    public Collection<Member> getAllMembers() {
        return members.values();
    }

    public Member getMemberById(Long id) {
        return members.get(id);
    }

    public Member addMember(Member member) {
        member.setId(memberIdCounter++);
        members.put(member.getId(), member);
        return member;
    }

    public Member updateMember(Long id, Member member) {
        if (!members.containsKey(id)) return null;
        member.setId(id);
        members.put(id, member);
        return member;
    }

    public boolean deleteMember(Long id) {
        return members.remove(id) != null;
    }

    // ================= BORROW =================

    public Collection<BorrowingRecord> getAllBorrowingRecords() {
        return records.values();
    }

    public BorrowingRecord borrowBook(BorrowingRecord record) {
        record.setId(recordIdCounter++);
        record.setBorrowDate(LocalDate.now());
        record.setDueDate(LocalDate.now().plusDays(7));

        Book book = books.get(record.getBookId());
        book.setAvailableCopies(book.getAvailableCopies() - 1);

        records.put(record.getId(), record);
        return record;
    }

    public BorrowingRecord returnBook(Long recordId) {
        BorrowingRecord record = records.get(recordId);
        if (record == null || record.getReturnDate() != null) return null;

        record.setReturnDate(LocalDate.now());
        Book book = books.get(record.getBookId());
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        return record;
    }

    // ================= REPORT =================

    public List<Book> getBooksDueOnDate(LocalDate date) {
        List<Book> result = new ArrayList<>();
        for (BorrowingRecord r : records.values()) {
            if (r.getDueDate().equals(date) && r.getReturnDate() == null) {
                result.add(books.get(r.getBookId()));
            }
        }
        return result;
    }
}