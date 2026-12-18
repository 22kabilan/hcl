package com.library.controller;

import com.library.model.Book;
import com.library.model.Loan;
import com.library.model.Member;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class LibraryController {

    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();
    private List<Loan> loans = new ArrayList<>();

    private long bookId = 1;
    private long memberId = 1;
    private long loanId = 1;

    public LibraryController() {
        books.add(new Book(bookId++, "Clean Code", "Robert C. Martin", "978-0132350884", 3));
        books.add(new Book(bookId++, "Effective Java", "Joshua Bloch", "978-0134685991", 2));
        members.add(new Member(memberId++, "Alice Johnson", "alice@school.edu", "STUDENT"));
        members.add(new Member(memberId++, "Mr. David Lee", "dlee@school.edu", "TEACHER"));
    }

    // --- Books ---
    @GetMapping("/books")
    public List<Book> getAllBooks() {
        return books;
    }

    @GetMapping("/books/{id}")
    public ResponseEntity<?> getBook(@PathVariable Long id) {
        for (Book b : books) {
            if (b.getId().equals(id)) {
                return ResponseEntity.ok(b);
            }
        }
        return ResponseEntity.status(404).body("Book not found");
    }

    @PostMapping("/books")
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        book.setId(bookId++);
        book.setAvailableCopies(book.getTotalCopies());
        books.add(book);
        return ResponseEntity.status(201).body(book);
    }

    @PutMapping("/books/{id}")
    public ResponseEntity<?> updateBook(@PathVariable Long id, @RequestBody Book updated) {
        for (Book b : books) {
            if (b.getId().equals(id)) {
                b.setTitle(updated.getTitle());
                b.setAuthor(updated.getAuthor());
                b.setIsbn(updated.getIsbn());
                b.setTotalCopies(updated.getTotalCopies());
                b.setAvailableCopies(updated.getTotalCopies());
                return ResponseEntity.ok(b);
            }
        }
        return ResponseEntity.status(404).body("Book not found");
    }

    @DeleteMapping("/books/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable Long id) {
        for (Book b : books) {
            if (b.getId().equals(id)) {
                books.remove(b);
                return ResponseEntity.noContent().build();
            }
        }
        return ResponseEntity.status(404).body("Book not found");
    }

    // --- Members ---
    @GetMapping("/members")
    public List<Member> getAllMembers() {
        return members;
    }

    @PostMapping("/members")
    public ResponseEntity<Member> addMember(@RequestBody Member member) {
        member.setId(memberId++);
        members.add(member);
        return ResponseEntity.status(201).body(member);
    }

    // --- Loans ---
    @GetMapping("/loans")
    public List<Loan> getAllLoans() {
        return loans;
    }

    @PostMapping("/loans")
    public ResponseEntity<?> borrowBook(@RequestBody Map<String, Long> body) {
        Long bId = body.get("bookId");
        Long mId = body.get("memberId");

        for (Book b : books) {
            if (b.getId().equals(bId) && b.getAvailableCopies() > 0) {
                b.setAvailableCopies(b.getAvailableCopies() - 1);
                Loan loan = new Loan(loanId++, bId, mId, LocalDate.now());
                loans.add(loan);
                return ResponseEntity.status(201).body(loan);
            }
        }
        return ResponseEntity.status(400).body("Cannot borrow book");
    }

    @PatchMapping("/loans/{id}/return")
    public ResponseEntity<?> returnBook(@PathVariable Long id) {
        for (Loan l : loans) {
            if (l.getId().equals(id) && "BORROWED".equals(l.getStatus())) {
                l.setStatus("RETURNED");
                l.setReturnedDate(LocalDate.now());
                return ResponseEntity.ok(l);
            }
        }
        return ResponseEntity.status(400).body("Cannot return book");
    }
}
