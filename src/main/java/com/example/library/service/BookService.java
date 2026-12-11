package com.example.library.service;
import com.example.library.dto.*; import com.example.library.entity.*; import com.example.library.exception.*; import com.example.library.repository.*; import org.springframework.data.domain.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
@Service @Transactional
public class BookService {
 private final BookRepository books; private final AuthorService authors; private final LoanRepository loans;
 public BookService(BookRepository books,AuthorService authors,LoanRepository loans){this.books=books;this.authors=authors;this.loans=loans;}
 public BookResponse create(BookRequest r){if(books.existsByIsbn(r.isbn()))throw new ConflictException("ISBN уже существует");if(r.availableCopies()>r.totalCopies())throw new BadRequestException("availableCopies не может превышать totalCopies");return map(books.save(new Book(r.title(),r.isbn(),r.publishYear(),r.totalCopies(),r.availableCopies(),authors.get(r.authorId()))));}
 @Transactional(readOnly=true) public PageResponse<BookResponse> findAll(int page,int size,String sort,String title,Long authorId){if(page<0||size<1||size>100)throw new BadRequestException("Некорректные параметры пагинации");Sort sorting=Sort.by("asc".equalsIgnoreCase(sort)?Sort.Direction.ASC:Sort.Direction.DESC,"title");Page<Book> result=books.search(blankToNull(title),authorId,PageRequest.of(page,size,sorting));return new PageResponse<>(result.getContent().stream().map(this::map).toList(),page,size,result.getTotalElements(),result.getTotalPages());}
 @Transactional(readOnly=true) public BookResponse findById(Long id){return map(get(id));}
 public BookResponse update(Long id,BookRequest r){Book b=get(id);if(!b.getIsbn().equals(r.isbn())&&books.existsByIsbn(r.isbn()))throw new ConflictException("ISBN уже существует");long borrowed=loans.countByBookIdAndReturnDateIsNull(id);if(r.totalCopies()<borrowed)throw new BadRequestException("totalCopies меньше числа выданных экземпляров");if(r.availableCopies()>r.totalCopies()-borrowed)throw new BadRequestException("Некорректное количество доступных экземпляров");b.setTitle(r.title());b.setIsbn(r.isbn());b.setPublishYear(r.publishYear());b.setTotalCopies(r.totalCopies());b.setAvailableCopies(r.availableCopies());b.setAuthor(authors.get(r.authorId()));return map(b);}
 public void delete(Long id){get(id);if(loans.existsByBookIdAndReturnDateIsNull(id))throw new ConflictException("Нельзя удалить книгу с невозвращёнными выдачами");books.deleteById(id);}
 public Book get(Long id){return books.findDetailedById(id).orElseThrow(()->new NotFoundException("Книга не найдена: "+id));}
 private String blankToNull(String s){return s==null||s.isBlank()?null:s;}
 private BookResponse map(Book b){return new BookResponse(b.getId(),b.getTitle(),b.getIsbn(),b.getPublishYear(),b.getTotalCopies(),b.getAvailableCopies(),b.getAuthor().getId(),b.getAuthor().getFullName());}
}
