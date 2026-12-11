package com.example.library.repository;
import com.example.library.entity.Loan; import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param; import java.time.LocalDate; import java.util.List;
public interface LoanRepository extends JpaRepository<Loan,Long> {
 long countByBookIdAndReturnDateIsNull(Long bookId); long countByReaderIdAndReturnDateIsNull(Long readerId);
 boolean existsByReaderIdAndReturnDateIsNullAndDueDateBefore(Long readerId,LocalDate date);
 boolean existsByBookIdAndReturnDateIsNull(Long bookId); boolean existsByReaderIdAndReturnDateIsNull(Long readerId);
 @EntityGraph(attributePaths={"book","book.author","reader"}) @Query("select l from Loan l where (:readerId is null or l.reader.id=:readerId) and ((:active is null) or (:active=true and l.returnDate is null) or (:active=false and l.returnDate is not null))") List<Loan> findFiltered(@Param("readerId") Long readerId,@Param("active") Boolean active);
 @EntityGraph(attributePaths={"book","book.author","reader"}) @Query("select l from Loan l where l.returnDate is null and l.dueDate < :today") List<Loan> findOverdue(@Param("today") LocalDate today);
}
