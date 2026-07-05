package com.coforge.ticketservice.entity;

import com.coforge.ticketservice.enums.TicketStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "tickets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ticketId;

    @Column(nullable = false)
    private Long bookingId;

    @Column(unique = true)
    private String pnrNumber;

    private LocalDateTime issueDate;

    @Enumerated(EnumType.STRING)
    private TicketStatus ticketStatus;

    private BigDecimal totalFare;
}