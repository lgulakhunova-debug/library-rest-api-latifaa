package com.example.library.entity;
import jakarta.persistence.*;
@Entity @Table(name="books", uniqueConstraints=@UniqueConstraint(columnNames="isbn"))
public class Book {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String title;
 @Column(nullable=false, unique=true) private String isbn;
 private Integer publishYear;
 @Column(nullable=false) private Integer totalCopies;
 @Column(nullable=false) private Integer availableCopies;
 @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="author_id", nullable=false) private Author author;
 protected Book() {}
 public Book(String title,String isbn,Integer publishYear,Integer totalCopies,Integer availableCopies,Author author){this.title=title;this.isbn=isbn;this.publishYear=publishYear;this.totalCopies=totalCopies;this.availableCopies=availableCopies;this.author=author;}
 public Long getId(){return id;} public String getTitle(){return title;} public void setTitle(String v){title=v;} public String getIsbn(){return isbn;} public void setIsbn(String v){isbn=v;}
 public Integer getPublishYear(){return publishYear;} public void setPublishYear(Integer v){publishYear=v;} public Integer getTotalCopies(){return totalCopies;} public void setTotalCopies(Integer v){totalCopies=v;}
 public Integer getAvailableCopies(){return availableCopies;} public void setAvailableCopies(Integer v){availableCopies=v;} public Author getAuthor(){return author;} public void setAuthor(Author v){author=v;}
}
