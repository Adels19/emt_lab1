package mk.ukim.finki.wp.exam.libraryapi.service.application.impl;

import mk.ukim.finki.wp.exam.libraryapi.model.domain.Book;
import mk.ukim.finki.wp.exam.libraryapi.model.domain.Author;
import mk.ukim.finki.wp.exam.libraryapi.model.enums.BookCategory;
import mk.ukim.finki.wp.exam.libraryapi.model.enums.BookState;
import mk.ukim.finki.wp.exam.libraryapi.repository.BookRepository;
import mk.ukim.finki.wp.exam.libraryapi.repository.AuthorRepository;
import mk.ukim.finki.wp.exam.libraryapi.service.application.BookService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookServiceImpl(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    @Override
    public Book create(String name, BookCategory category, Long authorId, Integer availableCopies) {
        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new RuntimeException("Author not found with id: " + authorId));

        Book book = new Book();
        book.setTitle(name);
        book.setCategory(category);
        book.setAuthor(author);
        book.setAvailableCopies(availableCopies);
        book.setState(BookState.GOOD);
        book.setCreatedAt(LocalDateTime.now());
        book.setUpdatedAt(LocalDateTime.now());

        return bookRepository.save(book);
    }

    @Override
    public Book update(Long id, String name, BookCategory category, Long authorId, Integer availableCopies) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));

        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new RuntimeException("Author not found with id: " + authorId));

        book.setTitle(name);
        book.setCategory(category);
        book.setAuthor(author);
        book.setAvailableCopies(availableCopies);
        book.setUpdatedAt(LocalDateTime.now());

        return bookRepository.save(book);
    }

    @Override
    public void deleteById(Long id) {
        bookRepository.deleteById(id);
    }

    @Override
    public Book markAsRented(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));

        if (book.getAvailableCopies() <= 0) {
            throw new RuntimeException("No available copies for book id: " + id);
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        book.setUpdatedAt(LocalDateTime.now());

        return bookRepository.save(book);
    }

    @Override
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Override
    public Optional<Book> findById(Long id) {
        return bookRepository.findById(id);
    }

    @Override
    public List<Book> findByCategory(BookCategory category) {
        return bookRepository.findByCategory(category);
    }

    @Override
    public List<Book> findByState(BookState state) {
        return bookRepository.findByState(state);
    }
}