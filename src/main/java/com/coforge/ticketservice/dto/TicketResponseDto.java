package com.coforge.ticketservice.dto;

import com.coforge.ticketservice.enums.TicketStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TicketResponseDto(

        Long ticketId,

        Long bookingId,

        String pnrNumber,

        TicketStatus ticketStatus,

        LocalDateTime issueDate,

        BigDecimal totalFare
) {
}