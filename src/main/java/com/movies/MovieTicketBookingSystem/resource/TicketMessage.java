package com.movies.MovieTicketBookingSystem.resource;


import com.movies.MovieTicketBookingSystem.domain.Show;
import com.movies.MovieTicketBookingSystem.domain.ShowSeat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class TicketMessage {

    private String  userName;
    private String  mobile;
    private String email;
    private Show show;
    private List<ShowSeat> seats;
}


