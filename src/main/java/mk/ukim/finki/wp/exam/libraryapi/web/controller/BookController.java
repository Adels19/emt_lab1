package mk.ukim.finki.wp.exam.libraryapi.web.controller;

import mk.ukim.finki.wp.exam.libraryapi.model.domain.Book;
import mk.ukim.finki.wp.exam.libraryapi.model.dto.CreateBookDto;
import mk.ukim.finki.wp.exam.libraryapi.model.dto.DisplayBookDto;
import mk.ukim.finki.wp.exam.libraryapi.service.application.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<DisplayBookDto> findAll() {
        return DisplayBookDto.from(bookService.findAll());
    }

    @GetMapping("/{id}")
    public DisplayBookDto findById(@PathVariable Long id) {
        Book book = bookService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found"));
        return DisplayBookDto.from(book);
    }

    @PostMapping
    public DisplayBookDto create(@RequestBody CreateBookDto createBookDto) {
        Book book = bookService.create(
                createBookDto.name(),
                createBookDto.category(),
                createBookDto.authorId(),
                createBookDto.availableCopies()
        );
        return DisplayBookDto.from(book);
    }

    @PutMapping("/{id}")
    public DisplayBookDto update(@PathVariable Long id, @RequestBody CreateBookDto updateBookDto) {
        Book book = bookService.update(
                id,
                updateBookDto.name(),
                updateBookDto.category(),
                updateBookDto.authorId(),
                updateBookDto.availableCopies()
        );
        return DisplayBookDto.from(book);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bookService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/rent")
    public DisplayBookDto markAsRented(@PathVariable Long id) {
        Book book = bookService.markAsRented(id);
        return DisplayBookDto.from(book);
    }

}
