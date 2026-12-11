package com.example.library.entity;
import jakarta.persistence.*; import java.time.LocalDate;
@Entity @Table(name="loans")
public class Loan {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="book_id",nullable=false) private Book book;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="reader_id",nullable=false) private Reader reader;
 @Column(nullable=false) private LocalDate loanDate; @Column(nullable=false) private LocalDate dueDate; private LocalDate returnDate;
 protected Loan() {}
 public Loan(Book book,Reader reader,LocalDate loanDate,LocalDate dueDate){this.book=book;this.reader=reader;this.loanDate=loanDate;this.dueDate=dueDate;}
 public Long getId(){return id;} public Book getBook(){return book;} public Reader getReader(){return reader;} public LocalDate getLoanDate(){return loanDate;} public LocalDate getDueDate(){return dueDate;} public LocalDate getReturnDate(){return returnDate;} public void setReturnDate(LocalDate v){returnDate=v;}
}
