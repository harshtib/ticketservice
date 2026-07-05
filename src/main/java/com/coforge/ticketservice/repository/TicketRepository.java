package com.coforge.ticketservice.repository;

import com.coforge.ticketservice.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TicketRepository
        extends JpaRepository<Ticket, Long> {

    Optional<Ticket> findByBookingId(Long bookingId);

    Optional<Ticket> findByPnrNumber(String pnrNumber);

    boolean existsByPnrNumber(String pnrNumber);
}