package org.bic.futsal_booking.Models;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BookingListResponse {

    private Long id;
    private String remarks;
    private double paymentAmount;
    private String paymentScreenshot;
    private LocalDateTime bookedAt;
    private String userName;

}
