package org.bic.futsal_booking.Models;

import lombok.Data;


import java.time.LocalDateTime;

@Data
public class BookingResponse {

    private Long bookingId;
    private String message;
    private LocalDateTime bookedAt;
    private String userName;


}
