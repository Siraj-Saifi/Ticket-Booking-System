package com.movies.MovieTicketBookingSystem.resource;


import com.movies.MovieTicketBookingSystem.enums.Genre;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@Builder
@AllArgsConstructor
@Data
public class MovieResource {

    private long id;

    private String title;

    private Genre genre;

    private List<ReviewResource> reviews;

}
