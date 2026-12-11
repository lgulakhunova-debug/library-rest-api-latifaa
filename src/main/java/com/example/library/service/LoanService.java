package com.example.library.service;
import com.example.library.dto.*; import com.example.library.entity.*; import com.example.library.exception.*; import com.example.library.repository.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.time.LocalDate; import java.util.List;
@Service @Transactional
public class LoanService {
 private final LoanRepository loans; private final BookRepository books; private final ReaderRepository readers;
 public LoanService(LoanRepository loans,BookRepository books,ReaderRepository readers){this.loans=loans;this.books=books;this.readers=readers;}
 public LoanResponse issue(Long readerId,Long bookId){
  Reader reader=readers.findById(readerId).orElseThrow(()->new NotFoundException("Читатель не найден: "+readerId));
  Book book=books.findDetailedById(bookId).orElseThrow(()->new NotFoundException("Книга не найдена: "+bookId));
  if(book.getAvailableCopies()<=0)throw new ConflictException("Нет доступных экземпляров книги");
  if(loans.countByReaderIdAndReturnDateIsNull(readerId)>=3)throw new ConflictException("Читатель уже имеет 3 невозвращённые книги");
  if(loans.existsByReaderIdAndReturnDateIsNullAndDueDateBefore(readerId,LocalDate.now()))throw new ConflictException("У читателя есть просроченная выдача");
  book.setAvailableCopies(book.getAvailableCopies()-1); Loan loan=loans.save(new Loan(book,reader,LocalDate.now(),LocalDate.now().plusDays(14)));return map(loan);
 }
 public LoanResponse returnBook(Long id){Loan loan=loans.findById(id).orElseThrow(()->new NotFoundException("Выдача не найдена: "+id));
  if(loan.getReturnDate()!=null)throw new ConflictException("Эта выдача уже возвращена");loan.setReturnDate(LocalDate.now());loan.getBook().setAvailableCopies(loan.getBook().getAvailableCopies()+1);return map(loan);
 }
 @Transactional(readOnly=true) public List<LoanResponse> findAll(Long readerId,Boolean active){return loans.findFiltered(readerId,active).stream().map(this::map).toList();}
 @Transactional(readOnly=true) public List<LoanResponse> findOverdue(){return loans.findOverdue(LocalDate.now()).stream().map(this::map).toList();}
 private LoanResponse map(Loan l){return new LoanResponse(l.getId(),l.getBook().getId(),l.getBook().getTitle(),l.getReader().getId(),l.getReader().getFullName(),l.getLoanDate(),l.getDueDate(),l.getReturnDate());}
}
