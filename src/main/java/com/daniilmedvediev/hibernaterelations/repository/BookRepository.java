package com.daniilmedvediev.hibernaterelations.repository;

import com.daniilmedvediev.hibernaterelations.model.Book;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByAuthorId(Long authorId);

    @Query("SELECT b FROM Book b JOIN FETCH b.genres g WHERE g.id = :genreId")
    List<Book> findByGenreId(Long genreId);
}
