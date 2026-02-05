package org.bic.futsal_booking.Models;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BookingRequest {

    @NotBlank(message = "remarks cannot be empty")
    @Size(min = 5, max = 50, message = "Invalid remarks length")
    private String remarks;

    @NotNull(message = "Amount cannot be null")
    private double paymentAmount;

    private LocalDateTime bookedAt;

    private String paymentScreenshot;

    @NotNull(message = "User ID is required")
    private Long userId;
}
