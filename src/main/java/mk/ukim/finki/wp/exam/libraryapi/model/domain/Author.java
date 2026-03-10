package mk.ukim.finki.wp.exam.libraryapi.model.domain;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
public class Author extends BaseAuditableEntity {

    private String name;
    private String surname;

    @ManyToOne
    @JoinColumn(name = "country_id")
    private Country country;

    public Author(String name, String surname, Country country) {
        this.name = name;
        this.surname = surname;
        this.country = country;
    }
}