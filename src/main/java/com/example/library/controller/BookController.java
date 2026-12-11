package com.example.library.controller;
import com.example.library.dto.*; import com.example.library.service.BookService; import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/books")
public class BookController {private final BookService service; public BookController(BookService service){this.service=service;}
 @PostMapping public ResponseEntity<BookResponse> create(@Valid @RequestBody BookRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.create(r));}
 @GetMapping public PageResponse<BookResponse> all(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="10") int size,@RequestParam(defaultValue="title,asc") String sort,@RequestParam(required=false) String title,@RequestParam(required=false) Long authorId){return service.findAll(page,size,sort,title,authorId);}
 @GetMapping("/{id}") public BookResponse one(@PathVariable Long id){return service.findById(id);}
 @PutMapping("/{id}") public BookResponse update(@PathVariable Long id,@Valid @RequestBody BookRequest r){return service.update(id,r);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){service.delete(id);return ResponseEntity.noContent().build();}
}
