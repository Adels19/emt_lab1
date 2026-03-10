package mk.ukim.finki.wp.exam.libraryapi.web.controller;

import mk.ukim.finki.wp.exam.libraryapi.model.domain.Author;
import mk.ukim.finki.wp.exam.libraryapi.model.dto.CreateAuthorDto;
import mk.ukim.finki.wp.exam.libraryapi.model.dto.DisplayAuthorDto;
import mk.ukim.finki.wp.exam.libraryapi.service.application.AuthorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping
    public List<DisplayAuthorDto> findAll() {
        return DisplayAuthorDto.from(authorService.findAll());
    }

    @GetMapping("/{id}")
    public DisplayAuthorDto findById(@PathVariable Long id) {
        Author author = authorService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Author not found"));
        return DisplayAuthorDto.from(author);
    }

    @PostMapping
    public DisplayAuthorDto create(@RequestBody CreateAuthorDto createAuthorDto) {
        Author author = authorService.create(
                createAuthorDto.name(),
                createAuthorDto.surname(),
                createAuthorDto.countryId()
        );
        return DisplayAuthorDto.from(author);
    }

    @PutMapping("/{id}")
    public DisplayAuthorDto update(@PathVariable Long id, @RequestBody CreateAuthorDto updateAuthorDto) {
        Author author = authorService.update(
                id,
                updateAuthorDto.name(),
                updateAuthorDto.surname(),
                updateAuthorDto.countryId()
        );
        return DisplayAuthorDto.from(author);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        authorService.deleteById(id);
    }
}