package com.example.library.repository;
import com.example.library.entity.Book; import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param; import org.springframework.data.domain.*; import java.util.Optional;
public interface BookRepository extends JpaRepository<Book,Long> {
 boolean existsByAuthorId(Long authorId); boolean existsByIsbn(String isbn);
 @EntityGraph(attributePaths="author") @Query("select b from Book b where (:title is null or lower(b.title) like lower(concat('%',:title,'%'))) and (:authorId is null or b.author.id=:authorId)") Page<Book> search(@Param("title") String title,@Param("authorId") Long authorId,Pageable pageable);
 @Override @EntityGraph(attributePaths="author") Page<Book> findAll(Pageable pageable);
 @EntityGraph(attributePaths="author") @Query("select b from Book b where b.id=:id") Optional<Book> findDetailedById(@Param("id") Long id);
}
