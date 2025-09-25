package com.movies.MovieTicketBookingSystem.resource;

import lombok.*;

import java.time.LocalDate;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor
@ToString
public class TicketResource {

    private long id;

    private String allottedSeats;

    private double amount;

    private Date bookedAt;

    private ShowResource show;

}
