package com.example.ticketreservation.dto;

import com.example.ticketreservation.model.ReservationStatus;

import java.time.LocalDateTime;

public record ReservationResponse(
        String id,
        String reservationCode,
        String eventId,
        String eventName,
        String customerId,
        String customerUsername,
        int seats,
        double totalAmount,
        ReservationStatus status,
        LocalDateTime reservedAt
) {}