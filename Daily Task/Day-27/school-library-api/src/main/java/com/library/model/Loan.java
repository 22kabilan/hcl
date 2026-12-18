package com.library.model;

import java.time.LocalDate;

public class Loan {
    private Long id;
    private Long bookId;
    private Long memberId;
    private LocalDate borrowedDate;
    private LocalDate returnedDate;
    private String status; // BORROWED or RETURNED

    public Loan() {}

    public Loan(Long id, Long bookId, Long memberId, LocalDate borrowedDate) {
        this.id = id;
        this.bookId = bookId;
        this.memberId = memberId;
        this.borrowedDate = borrowedDate;
        this.status = "BORROWED";
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getBookId() { return bookId; }
    public void setBookId(Long bookId) { this.bookId = bookId; }

    public Long getMemberId() { return memberId; }
    public void setMemberId(Long memberId) { this.memberId = memberId; }

    public LocalDate getBorrowedDate() { return borrowedDate; }
    public void setBorrowedDate(LocalDate borrowedDate) { this.borrowedDate = borrowedDate; }

    public LocalDate getReturnedDate() { return returnedDate; }
    public void setReturnedDate(LocalDate returnedDate) { this.returnedDate = returnedDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
