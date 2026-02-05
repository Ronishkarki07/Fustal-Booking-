package org.bic.futsal_booking.Service;


import org.bic.futsal_booking.Models.BookingListResponse;
import org.bic.futsal_booking.Models.BookingRequest;
import org.bic.futsal_booking.Models.BookingResponse;

import java.util.List;

public interface BookingService {
    public BookingResponse createBooking(BookingRequest bookingRequest);
    List<BookingListResponse> getBookingList();
    Long countBookings();

}
