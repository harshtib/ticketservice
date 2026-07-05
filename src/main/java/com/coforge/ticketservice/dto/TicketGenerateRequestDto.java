package com.coforge.ticketservice.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record TicketGenerateRequestDto(

        @NotNull
        Long bookingId,

        @Positive
        BigDecimal totalFare
) {
}