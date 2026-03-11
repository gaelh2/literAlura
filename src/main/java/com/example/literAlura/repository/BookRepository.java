package com.example.literAlura.repository;

import com.example.literAlura.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
    
    List<Book> findByTitleContainingIgnoreCase(String title);
    
    List<Book> findByLanguage(String language);
    
    List<Book> findByAuthorName(String authorName);
    
    @Query("SELECT COUNT(b) FROM Book b WHERE b.language = :language")
    Long countBooksByLanguage(@Param("language") String language);
    
    boolean existsByTitleAndAuthorName(String title, String authorName);
    
    Optional<Book> findByGutendexId(Integer gutendexId);
}
