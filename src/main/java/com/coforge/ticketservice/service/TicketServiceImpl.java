package com.coforge.ticketservice.service;

import com.coforge.ticketservice.dto.*;
import com.coforge.ticketservice.entity.Ticket;
import com.coforge.ticketservice.enums.TicketStatus;
import com.coforge.ticketservice.exception.*;
import com.coforge.ticketservice.repository.TicketRepository;
import com.coforge.ticketservice.util.PnrGeneratorUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TicketServiceImpl
        implements TicketService {

    private final TicketRepository ticketRepository;

    private final PnrGeneratorUtil pnrUtil;

    @Override
    public TicketResponseDto generateTicket(
            TicketGenerateRequestDto dto) {

        String pnr;

        do {
            pnr = pnrUtil.generatePNR();
        }
        while(ticketRepository.existsByPnrNumber(pnr));

        Ticket ticket = new Ticket();

        ticket.setBookingId(dto.bookingId());

        ticket.setPnrNumber(pnr);

        ticket.setIssueDate(LocalDateTime.now());

        ticket.setTicketStatus(
                TicketStatus.GENERATED);

        ticket.setTotalFare(
                dto.totalFare());

        Ticket savedTicket =
                ticketRepository.save(ticket);

        return mapToDto(savedTicket);
    }

    @Override
    public TicketResponseDto getTicketById(
            Long ticketId) {

        Ticket ticket =
                ticketRepository.findById(ticketId)
                        .orElseThrow(() ->
                                new TicketNotFoundException(
                                        "Ticket Not Found"));

        return mapToDto(ticket);
    }

    @Override
    public TicketResponseDto getTicketByBookingId(
            Long bookingId) {

        Ticket ticket =
                ticketRepository
                        .findByBookingId(bookingId)
                        .orElseThrow(() ->
                                new TicketNotFoundException(
                                        "Ticket Not Found"));

        return mapToDto(ticket);
    }

    @Override
    public String cancelTicket(
            Long ticketId) {

        Ticket ticket =
                ticketRepository.findById(ticketId)
                        .orElseThrow(() ->
                                new TicketNotFoundException(
                                        "Ticket Not Found"));

        if(ticket.getTicketStatus()
                == TicketStatus.CANCELLED) {

            throw new TicketAlreadyCancelledException(
                    "Ticket Already Cancelled");
        }

        ticket.setTicketStatus(
                TicketStatus.CANCELLED);

        ticketRepository.save(ticket);

        return "Ticket Cancelled Successfully";
    }

    private TicketResponseDto mapToDto(
            Ticket ticket) {

        return new TicketResponseDto(

                ticket.getTicketId(),

                ticket.getBookingId(),

                ticket.getPnrNumber(),

                ticket.getTicketStatus(),

                ticket.getIssueDate(),

                ticket.getTotalFare()
        );
    }
}