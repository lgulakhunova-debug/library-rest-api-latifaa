package com.example.library.controller;
import com.example.library.dto.*; import com.example.library.service.LoanService; import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/loans")
public class LoanController {private final LoanService service; public LoanController(LoanService service){this.service=service;}
 @PostMapping public ResponseEntity<LoanResponse> issue(@Valid @RequestBody LoanRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.issue(r.readerId(),r.bookId()));}
 @PostMapping("/{id}/return") public LoanResponse returnBook(@PathVariable Long id){return service.returnBook(id);}
 @GetMapping public List<LoanResponse> all(@RequestParam(required=false) Long readerId,@RequestParam(required=false) Boolean active){return service.findAll(readerId,active);}
 @GetMapping("/overdue") public List<LoanResponse> overdue(){return service.findOverdue();}
}
