package mk.ukim.finki.wp.exam.libraryapi.service.application;

import mk.ukim.finki.wp.exam.libraryapi.model.domain.Book;
import mk.ukim.finki.wp.exam.libraryapi.model.enums.BookCategory;
import mk.ukim.finki.wp.exam.libraryapi.model.enums.BookState;

import java.util.List;
import java.util.Optional;

public interface BookService {

    // Додавање нова книга
    Book create(String name, BookCategory category, Long authorId, Integer availableCopies);

    // Ажурирање на постоечка книга
    Book update(Long id, String name, BookCategory category, Long authorId, Integer availableCopies);

    // Бришење книга
    void deleteById(Long id);

    // Обележување книга како изнајмена
    Book markAsRented(Long id);

    // Сите книги
    List<Book> findAll();

    // Наоѓање книга по id
    Optional<Book> findById(Long id);

    // По категорија
    List<Book> findByCategory(BookCategory category);

    // По состојба
    List<Book> findByState(BookState state);
}