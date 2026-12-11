package com.example.library.controller;
import com.example.library.dto.*; import com.example.library.service.ReaderService; import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/readers")
public class ReaderController {private final ReaderService service; public ReaderController(ReaderService service){this.service=service;}
 @PostMapping public ResponseEntity<ReaderResponse> create(@Valid @RequestBody ReaderRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.create(r));}
 @GetMapping public List<ReaderResponse> all(){return service.findAll();} @GetMapping("/{id}") public ReaderResponse one(@PathVariable Long id){return service.findById(id);}
 @PutMapping("/{id}") public ReaderResponse update(@PathVariable Long id,@Valid @RequestBody ReaderRequest r){return service.update(id,r);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){service.delete(id);return ResponseEntity.noContent().build();}
}
