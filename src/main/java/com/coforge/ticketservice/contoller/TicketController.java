package com.coforge.ticketservice.controller;

import com.coforge.ticketservice.dto.*;
import com.coforge.ticketservice.service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    @PostMapping("/generate")
    public TicketResponseDto generateTicket(
            @Valid
            @RequestBody
            TicketGenerateRequestDto dto) {

        return ticketService.generateTicket(dto);
    }

    @GetMapping("/{ticketId}")
    public TicketResponseDto getTicket(
            @PathVariable Long ticketId) {

        return ticketService.getTicketById(ticketId);
    }

    @GetMapping("/booking/{bookingId}")
    public TicketResponseDto getTicketByBooking(
            @PathVariable Long bookingId) {

        return ticketService
                .getTicketByBookingId(bookingId);
    }

    @PutMapping("/cancel/{ticketId}")
    public String cancelTicket(
            @PathVariable Long ticketId) {

        return ticketService.cancelTicket(ticketId);
    }
}