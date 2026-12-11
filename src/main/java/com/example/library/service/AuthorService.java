package com.example.library.service;
import com.example.library.dto.*; import com.example.library.entity.Author; import com.example.library.exception.*; import com.example.library.repository.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.List;
@Service @Transactional
public class AuthorService {
 private final AuthorRepository authors; private final BookRepository books;
 public AuthorService(AuthorRepository authors,BookRepository books){this.authors=authors;this.books=books;}
 public AuthorResponse create(AuthorRequest r){Author a=authors.save(new Author(r.fullName(),r.birthYear()));return map(a);}
 @Transactional(readOnly=true) public List<AuthorResponse> findAll(){return authors.findAll().stream().map(this::map).toList();}
 @Transactional(readOnly=true) public AuthorResponse findById(Long id){return map(get(id));}
 public AuthorResponse update(Long id,AuthorRequest r){Author a=get(id);a.setFullName(r.fullName());a.setBirthYear(r.birthYear());return map(a);}
 public void delete(Long id){get(id);if(books.existsByAuthorId(id))throw new ConflictException("Нельзя удалить автора, у которого есть книги");authors.deleteById(id);}
 public Author get(Long id){return authors.findById(id).orElseThrow(()->new NotFoundException("Автор не найден: "+id));}
 private AuthorResponse map(Author a){return new AuthorResponse(a.getId(),a.getFullName(),a.getBirthYear());}
}
