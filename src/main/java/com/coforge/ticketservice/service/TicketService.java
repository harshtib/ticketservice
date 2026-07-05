package com.coforge.ticketservice.service;

import com.coforge.ticketservice.dto.*;

public interface TicketService {

    TicketResponseDto generateTicket(
            TicketGenerateRequestDto dto);

    TicketResponseDto getTicketById(
            Long ticketId);

    TicketResponseDto getTicketByBookingId(
            Long bookingId);

    String cancelTicket(
            Long ticketId);
}