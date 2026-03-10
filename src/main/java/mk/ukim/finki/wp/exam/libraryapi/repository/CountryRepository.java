package mk.ukim.finki.wp.exam.libraryapi.repository;


import mk.ukim.finki.wp.exam.libraryapi.model.domain.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CountryRepository extends JpaRepository<Country, Long> {
}
