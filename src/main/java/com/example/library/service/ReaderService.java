package com.example.library.service;
import com.example.library.dto.*; import com.example.library.entity.Reader; import com.example.library.exception.*; import com.example.library.repository.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.List;
@Service @Transactional
public class ReaderService {
 private final ReaderRepository readers; private final LoanRepository loans;
 public ReaderService(ReaderRepository readers,LoanRepository loans){this.readers=readers;this.loans=loans;}
 public ReaderResponse create(ReaderRequest r){if(readers.existsByEmail(r.email()))throw new ConflictException("Email уже существует");return map(readers.save(new Reader(r.fullName(),r.email(),r.phone())));}
 @Transactional(readOnly=true) public List<ReaderResponse> findAll(){return readers.findAll().stream().map(this::map).toList();}
 @Transactional(readOnly=true) public ReaderResponse findById(Long id){return map(get(id));}
 public ReaderResponse update(Long id,ReaderRequest r){Reader a=get(id);if(!a.getEmail().equals(r.email())&&readers.existsByEmail(r.email()))throw new ConflictException("Email уже существует");a.setFullName(r.fullName());a.setEmail(r.email());a.setPhone(r.phone());return map(a);}
 public void delete(Long id){get(id);if(loans.existsByReaderIdAndReturnDateIsNull(id))throw new ConflictException("Нельзя удалить читателя с невозвращёнными выдачами");readers.deleteById(id);}
 public Reader get(Long id){return readers.findById(id).orElseThrow(()->new NotFoundException("Читатель не найден: "+id));}
 private ReaderResponse map(Reader r){return new ReaderResponse(r.getId(),r.getFullName(),r.getEmail(),r.getPhone());}
}
