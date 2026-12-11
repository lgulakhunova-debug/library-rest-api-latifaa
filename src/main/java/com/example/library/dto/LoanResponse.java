package com.example.library.dto;
import java.time.LocalDate;
public record LoanResponse(Long id,Long bookId,String bookTitle,Long readerId,String readerName,LocalDate loanDate,LocalDate dueDate,LocalDate returnDate) {}
