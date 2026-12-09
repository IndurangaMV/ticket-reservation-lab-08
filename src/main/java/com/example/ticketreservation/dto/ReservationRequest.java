package com.example.ticketreservation.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record ReservationRequest(
        @NotBlank(message = "Event ID is required")
        String eventId,

        @Min(value = 1, message = "You must reserve at least 1 seat")
        @Max(value = 10, message = "You can reserve a maximum of 10 seats per booking")
        int seats
) {}