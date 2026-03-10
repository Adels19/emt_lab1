package mk.ukim.finki.wp.exam.libraryapi.repository;

import mk.ukim.finki.wp.exam.libraryapi.model.domain.Book;
import mk.ukim.finki.wp.exam.libraryapi.model.enums.BookCategory;
import mk.ukim.finki.wp.exam.libraryapi.model.enums.BookState;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByCategory(BookCategory category);
    List<Book> findByState(BookState state);

}