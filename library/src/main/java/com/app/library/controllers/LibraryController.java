package com.app.library.controller;

import com.app.library.model.Book;
import com.app.library.model.Member;
import com.app.library.model.BorrowingRecord;
import com.app.library.service.LibraryService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.format.annotation.DateTimeFormat;

@RestController
[cite_start]@RequestMapping("/api") // [cite: 994]
public class LibraryController {

    private static final Logger logger = LoggerFactory.getLogger(LibraryController.class);

    @Autowired
    private LibraryService libraryService;

    // ========================================================================
    // 1. Book Endpoints
    // ========================================================================

    [cite_start]// Get all books [cite: 1002-1009]
    @GetMapping("/books")
    public ResponseEntity<List<Book>> getAllBooks() {
        List<Book> books = libraryService.getAllBooks();
        logger.info("The list of books returned " + books);
        return new ResponseEntity<>(books, HttpStatus.OK);
    }

    [cite_start]// Get a book by ID [cite: 1011-1017]
    @GetMapping("/books/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        Optional<Book> book = libraryService.getBookById(id);
        logger.info("The book returned " + book);
        return book.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    [cite_start]// Add a new book [cite: 1019-1027]
    @PostMapping("/books")
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        libraryService.addBook(book);
        logger.info("The book was added");
        return new ResponseEntity<>(book, HttpStatus.CREATED);
    }

    [cite_start]// Update a book [cite: 1030-1038]
    @PutMapping("/books/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book updatedBook) {
        if (!libraryService.getBookById(id).isPresent()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        updatedBook.setId(id);
        libraryService.updateBook(updatedBook);
        logger.info("The book has been updated " + updatedBook);
        return new ResponseEntity<>(updatedBook, HttpStatus.OK);
    }

    [cite_start]// Delete a book [cite: 1040-1046]
    @DeleteMapping("/books/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        if (!libraryService.getBookById(id).isPresent()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        libraryService.deleteBook(id);
        logger.info("The book has been deleted ");
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // ========================================================================
    // 2. Member Endpoints
    // ========================================================================

    [cite_start]// Get all members [cite: 1048-1052]
    @GetMapping("/members")
    public ResponseEntity<List<Member>> getAllMembers() {
        List<Member> members = libraryService.getAllMembers();
        logger.info("The members in the system " + members);
        return new ResponseEntity<>(members, HttpStatus.OK);
    }

    [cite_start]// Get a member by ID [cite: 1054-1061]
    @GetMapping("/members/{id}")
    public ResponseEntity<Member> getMemberById(@PathVariable Long id) {
        Optional<Member> member = libraryService.getMemberById(id);
        logger.info("The member you retrieved " + member);
        return member.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    [cite_start]// Add a new member [cite: 1063-1068]
    @PostMapping("/members")
    public ResponseEntity<Member> addMember(@RequestBody Member member) {
        libraryService.addMember(member);
        logger.info("The member has been added ");
        return new ResponseEntity<>(member, HttpStatus.CREATED);
    }

    [cite_start]// Update a member [cite: 1070-1077]
    @PutMapping("/members/{id}")
    public ResponseEntity<Member> updateMember(@PathVariable Long id, @RequestBody Member updatedMember) {
        if (!libraryService.getMemberById(id).isPresent()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        updatedMember.setId(id);
        libraryService.updateMember(updatedMember);
        logger.info("The member has been updated " + updatedMember);
        return new ResponseEntity<>(updatedMember, HttpStatus.OK);
    }

    [cite_start]// Delete a member [cite: 1079-1085]
    @DeleteMapping("/members/{id}")
    public ResponseEntity<Void> deleteMember(@PathVariable Long id) {
        if (!libraryService.getMemberById(id).isPresent()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        libraryService.deleteMember(id);
        logger.info("The member has been deleted " + id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // ========================================================================
    // 3. BorrowingRecord Endpoints
    // ========================================================================

    [cite_start]// Get all borrowing records [cite: 1088-1094]
    @GetMapping("/borrowing-records")
    public ResponseEntity<List<BorrowingRecord>> getAllBorrowingRecords() {
        List<BorrowingRecord> records = libraryService.getAllBorrowingRecords();
        logger.info("The records has been retrieved " + records);
        return new ResponseEntity<>(records, HttpStatus.OK);
    }

    [cite_start]// Borrow a book [cite: 1096-1103]
    @PostMapping("/borrow")
    public ResponseEntity<BorrowingRecord> borrowBook(@RequestBody BorrowingRecord record) {
        // Set dates handled in Service or here? Lab 3 puts logic in Controller partially but Service recommended
        // In previous Service code, we put logic in borrowBook method. 
        // Controller just passes the record.
        libraryService.borrowBook(record); 
        logger.info("The book has been borrowed " + record);
        return new ResponseEntity<>(record, HttpStatus.CREATED);
    }

    [cite_start]// Return a book [cite: 1105-1107]
    @PutMapping("/return/{recordId}")
    public ResponseEntity<Void> returnBook(@PathVariable Long recordId) {
        libraryService.returnBook(recordId, LocalDate.now());
        logger.info("The book has been returned " + recordId);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    // ========================================================================
    // 4. Search Endpoints (Lab 4)
    // ========================================================================

    [cite_start]// 1. ค้นหาหนังสือตามประเภท (Genre) [cite: 215-225]
    // ตัวอย่าง: GET /api/books/genre?genre=Fiction
    @GetMapping("/books/genre")
    public ResponseEntity<List<Book>> getBooksByGenre(@RequestParam String genre) {
        List<Book> books = libraryService.getBooksByGenre(genre);
        logger.info("The books retrieved for genre " + genre);
        return new ResponseEntity<>(books, HttpStatus.OK);
    }

    [cite_start]// 2. ค้นหาตามผู้แต่งและประเภท (Author & Genre) [cite: 226-232]
    // ตัวอย่าง: GET /api/books/author/Harper%20Lee?genre=Fiction
    @GetMapping("/books/author/{author}")
    public ResponseEntity<List<Book>> getBooksByAuthor(
            @PathVariable String author,
            @RequestParam(required = false) String genre) {
        List<Book> books = libraryService.getBooksByAuthorAndGenre(author, genre);
        logger.info("The books retrieved for the author " + author + " and genre " + genre);
        return new ResponseEntity<>(books, HttpStatus.OK);
    }

    [cite_start]// 3. หาหนังสือที่ครบกำหนดคืนตามวันที่ระบุ (Due Date) [cite: 233-239]
    // ตัวอย่าง: GET /api/books/dueondate?dueDate=22/03/2025
    @GetMapping("/books/dueondate")
    public ResponseEntity<List<Book>> getBooksDueOnDate(
            @RequestParam("dueDate") @DateTimeFormat(pattern = "dd/MM/yyyy") LocalDate dueDate) {
        List<Book> books = libraryService.getBooksDueOnDate(dueDate);
        logger.info("The books retrieved by due date " + dueDate);
        return new ResponseEntity<>(books, HttpStatus.OK);
    }

    [cite_start]// 4. เช็ควันที่หนังสือจะว่างให้ยืม (Check Availability) [cite: 240-249]
    // ตัวอย่าง: GET /api/bookavailabileDate?bookId=1
    @GetMapping("/bookavailabileDate") // ชื่อ endpoint ตาม Lab guide เป๊ะๆ (แม้จะมี typo คำว่า availabile)
    public ResponseEntity<LocalDate> checkAvailability(@RequestParam Long bookId) {
        LocalDate avlDate = libraryService.checkAvailability(bookId);
        
        if (avlDate == null) {
            // กรณีไม่พบหนังสือ หรือ id ผิด
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        
        // คืนค่าวันที่ว่าง (ถ้าว่างอยู่แล้วจะได้ค่าเป็น วันปัจจุบัน)
        return new ResponseEntity<>(avlDate, HttpStatus.OK);
    }
}