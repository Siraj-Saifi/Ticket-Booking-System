package com.movies.MovieTicketBookingSystem.service;


import com.movies.MovieTicketBookingSystem.domain.Movie;
import com.movies.MovieTicketBookingSystem.repository.MovieRepository;
import com.movies.MovieTicketBookingSystem.resource.MovieResource;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Objects;
import java.util.Optional;

@Slf4j
@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    public MovieResource addMovie(MovieResource movieRequest){
        Movie movie = Movie.toEntity(movieRequest);

        if (movieRepository.existsByTitle(movieRequest.getTitle())){
            return Movie.toResource(movie);
        }

        movie = movieRepository.save(movie);

        log.info("Added New Movie"+ movie.toString());

        return Movie.toResource(movie);

    }

    public MovieResource getMovie(long id){
        //add id check if valid
        Optional<Movie> movie = movieRepository.findById(id);

        if(movie.isEmpty()){
            throw new EntityNotFoundException("Movie not Fount: "+id);
        }

        return Movie.toResource(movie.get());
    }

    public MovieResource getMovie(String title){
        //add id check if valid
        Movie movie = movieRepository.findByTitle(title);

        if (Objects.isNull(movie)){
            throw new EntityNotFoundException("Movie not Fount: "+title);
        }
        return Movie.toResource(movie);
    }
}
