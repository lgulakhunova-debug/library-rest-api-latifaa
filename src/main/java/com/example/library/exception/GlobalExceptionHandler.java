package com.example.library.exception;
import jakarta.servlet.http.HttpServletRequest; import org.springframework.dao.DataIntegrityViolationException; import org.springframework.http.*; import org.springframework.http.converter.HttpMessageNotReadableException; import org.springframework.web.bind.MethodArgumentNotValidException; import org.springframework.web.bind.annotation.*; import java.time.Instant; import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(NotFoundException.class) public ResponseEntity<Map<String,Object>> notFound(NotFoundException e,HttpServletRequest r){return body(HttpStatus.NOT_FOUND,e.getMessage(),r);}
 @ExceptionHandler(ConflictException.class) public ResponseEntity<Map<String,Object>> conflict(ConflictException e,HttpServletRequest r){return body(HttpStatus.CONFLICT,e.getMessage(),r);}
 @ExceptionHandler({BadRequestException.class,MethodArgumentNotValidException.class,HttpMessageNotReadableException.class}) public ResponseEntity<Map<String,Object>> bad(Exception e,HttpServletRequest r){String message=e instanceof MethodArgumentNotValidException m?m.getBindingResult().getFieldErrors().stream().map(x->x.getField()+": "+x.getDefaultMessage()).findFirst().orElse("Ошибка валидации"):e.getMessage();return body(HttpStatus.BAD_REQUEST,message,r);}
 @ExceptionHandler(DataIntegrityViolationException.class) public ResponseEntity<Map<String,Object>> integrity(DataIntegrityViolationException e,HttpServletRequest r){return body(HttpStatus.CONFLICT,"Нарушено ограничение уникальности или целостности данных",r);}
 private ResponseEntity<Map<String,Object>> body(HttpStatus s,String message,HttpServletRequest r){Map<String,Object> m=new LinkedHashMap<>();m.put("timestamp",Instant.now());m.put("status",s.value());m.put("error",s.getReasonPhrase());m.put("message",message);m.put("path",r.getRequestURI());return ResponseEntity.status(s).body(m);}
}
