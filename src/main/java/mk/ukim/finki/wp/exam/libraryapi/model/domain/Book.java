package mk.ukim.finki.wp.exam.libraryapi.model.domain;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import mk.ukim.finki.wp.exam.libraryapi.model.enums.BookCategory;
import mk.ukim.finki.wp.exam.libraryapi.model.enums.BookState;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
public class Book extends BaseAuditableEntity {

    @Column(name = "name")
    private String title;

    @Enumerated(EnumType.STRING)
    private BookCategory category;

    @ManyToOne
    private Author author;

    @Enumerated(EnumType.STRING)
    private BookState state;

    @Column(name = "available_copies")
    private Integer availableCopies;

    public Book(String title, BookCategory category, Author author, Integer availableCopies) {
        this.title = title;
        this.category = category;
        this.author = author;
        this.availableCopies = availableCopies;
        this.state = BookState.GOOD;
    }
}
