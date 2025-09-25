package com.movies.MovieTicketBookingSystem.repository;

import com.movies.MovieTicketBookingSystem.domain.ShowSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShowSeatsRepository extends JpaRepository<ShowSeat, Long> {
}
