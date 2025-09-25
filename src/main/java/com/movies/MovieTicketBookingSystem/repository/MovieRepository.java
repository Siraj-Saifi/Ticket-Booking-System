package com.movies.MovieTicketBookingSystem.repository;

import com.movies.MovieTicketBookingSystem.domain.Movie;
import com.movies.MovieTicketBookingSystem.enums.Genre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

    boolean existsByTitle(String title);

    public Movie findByTitle(String title);

    public List<Movie> findByGenre(Genre genre);
}
