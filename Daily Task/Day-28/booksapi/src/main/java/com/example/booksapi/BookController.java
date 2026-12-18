
package com.example.booksapi;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    // Temporary in-memory storage
    private List<Book> books = new ArrayList<>();

    // To generate book IDs
    private int nextId = 1;

    // 1. GET - Get all books
    @GetMapping
    public List<Book> getAllBooks() {
        return books;
    }

    // 2. GET - Get one book by ID
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable int id) {

        for (Book book : books) {
            if (book.getId() == id) {
                return ResponseEntity.ok(book);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // 3. POST - Add a new book
    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) {

        book.setId(nextId++);

        books.add(book);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(book.getId())
                .toUri();

        return ResponseEntity.created(location).body(book);
    }

    // 4. PUT - Update a book
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(
            @PathVariable int id,
            @RequestBody Book updatedBook) {

        for (Book book : books) {

            if (book.getId() == id) {

                book.setTitle(updatedBook.getTitle());
                book.setAuthor(updatedBook.getAuthor());

                return ResponseEntity.ok(book);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // 5. DELETE - Delete a book
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable int id) {

        for (Book book : books) {

            if (book.getId() == id) {

                books.remove(book);

                return ResponseEntity.noContent().build();
            }
        }

        return ResponseEntity.notFound().build();
    }

    // 6. SEARCH - Search using query parameters
    @GetMapping("/search")
    public List<Book> searchBooks(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author) {

        List<Book> result = new ArrayList<>();

        for (Book book : books) {

            boolean titleMatch = title == null ||
                    book.getTitle().toLowerCase()
                            .contains(title.toLowerCase());

            boolean authorMatch = author == null ||
                    book.getAuthor().toLowerCase()
                            .contains(author.toLowerCase());

            if (titleMatch && authorMatch) {
                result.add(book);
            }
        }

        return result;
    }
}
