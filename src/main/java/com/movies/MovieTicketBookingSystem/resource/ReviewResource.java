package com.movies.MovieTicketBookingSystem.resource;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@Builder
public class ReviewResource {

    private String moiveReview;

    private double rating;

    private Long movieId;

}
