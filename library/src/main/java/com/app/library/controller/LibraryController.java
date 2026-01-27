package com.app.library.controller;

import com.app.library.models.Book;
import com.app.library.models.BorrowingRecord;
import com.app.library.models.Member;
import com.app.library.services.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/api/library")
public class LibraryController {

    @Autowired
    private LibraryService libraryService;

    // ================= BOOK =================

    @GetMapping("/books")
    public Collection<Book> getAllBooks() {
        return libraryService.getAllBooks();
    }

    @GetMapping("/books/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        Book book = libraryService.getBookById(id);
        if (book == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok(book);
    }

    @PostMapping("/books")
    public ResponseEntity<?> addBook(@RequestBody Book book) {
        libraryService.addBook(book);
        return ResponseEntity.status(HttpStatus.CREATED).body("Book added successfully!");
    }

    @PutMapping("/books/{id}")
    public ResponseEntity<?> updateBook(@PathVariable Long id, @RequestBody Book book) {
        Book updated = libraryService.updateBook(id, book);
        if (updated == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok("Book updated successfully!");
    }

    @DeleteMapping("/books/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable Long id) {
        Book book = libraryService.getBookById(id);
        if (book == null)
            return ResponseEntity.notFound().build();
        libraryService.deleteBook(id);
        return ResponseEntity.ok().build();
    }

    // ================= MEMBER =================

    @GetMapping("/members")
    public Collection<Member> getAllMembers() {
        return libraryService.getAllMembers();
    }

    @GetMapping("/members/{id}")
    public ResponseEntity<Member> getMemberById(@PathVariable Long id) {
        Member member = libraryService.getMemberById(id);
        if (member == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok(member);
    }

    @PostMapping("/members")
    public ResponseEntity<?> addMember(@RequestBody Member member) {
        libraryService.addMember(member);
        return ResponseEntity.status(HttpStatus.CREATED).body("Member added successfully!");
    }

    @PutMapping("/members/{id}")
    public ResponseEntity<?> updateMember(@PathVariable Long id, @RequestBody Member member) {
        Member updated = libraryService.updateMember(id, member);
        if (updated == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok("Member updated successfully!");
    }

    @DeleteMapping("/members/{id}")
    public ResponseEntity<?> deleteMember(@PathVariable Long id) {
        Member member = libraryService.getMemberById(id);
        if (member == null)
            return ResponseEntity.notFound().build();
        libraryService.deleteMember(id);
        return ResponseEntity.ok().build();
    }

    // ================= BORROW =================

    @GetMapping("/borrowing-records")
    public ResponseEntity<Collection<BorrowingRecord>> getAllBorrowingRecords() {
        return ResponseEntity.ok(libraryService.getAllBorrowingRecords());
    }

    @PostMapping("/borrow")
    public ResponseEntity<?> borrowBook(@RequestBody BorrowingRecord record) {
        Book book = libraryService.getBookById(record.getBookId());
        Member member = libraryService.getMemberById(record.getMemberId());

        if (book == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Book with id " + record.getBookId() + " not found!");

        if (member == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Member with id " + record.getMemberId() + " not found!");

        if (book.getAvailableCopies() <= 0)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("No available copies of this book!");

        libraryService.borrowBook(record);
        return ResponseEntity.status(HttpStatus.CREATED).body("Book borrowed successfully!");
    }

    @PostMapping("/return/{recordId}")
    public ResponseEntity<?> returnBook(@PathVariable Long recordId) {
        BorrowingRecord returned = libraryService.returnBook(recordId);
        if (returned == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok("Book returned successfully!");
    }

    // ================= REPORT =================

    @GetMapping("/duedate")
    public ResponseEntity<?> getBooksDueOnDate(@RequestParam String dueDate) {
        return ResponseEntity.ok(libraryService.getAllBorrowingRecords());
    }
}