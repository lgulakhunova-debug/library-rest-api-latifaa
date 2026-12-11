package com.example.library.controller;
import com.example.library.dto.*; import com.example.library.service.AuthorService; import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/authors")
public class AuthorController {private final AuthorService service; public AuthorController(AuthorService service){this.service=service;}
 @PostMapping public ResponseEntity<AuthorResponse> create(@Valid @RequestBody AuthorRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.create(r));}
 @GetMapping public List<AuthorResponse> all(){return service.findAll();} @GetMapping("/{id}") public AuthorResponse one(@PathVariable Long id){return service.findById(id);}
 @PutMapping("/{id}") public AuthorResponse update(@PathVariable Long id,@Valid @RequestBody AuthorRequest r){return service.update(id,r);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){service.delete(id);return ResponseEntity.noContent().build();}
}
