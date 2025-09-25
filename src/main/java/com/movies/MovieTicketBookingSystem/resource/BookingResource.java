package com.movies.MovieTicketBookingSystem.resource;

import com.movies.MovieTicketBookingSystem.enums.SeatType;
import lombok.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class BookingResource {

    @NotEmpty(message = "SeatNumbers cannot be empty")
    private Set<String> seatNumbers;

    @Min(value = 1, message = "Invalid user ID")
    private long userId;

    @Min(value = 1, message = "Invalid show ID")
    private long showId;

    @NotNull(message = "SeatType cannot be null")
    private SeatType seatType;
}
