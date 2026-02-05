package org.bic.futsal_booking.Controller;


import org.bic.futsal_booking.Models.BookingListResponse;
import org.bic.futsal_booking.Models.BookingRequest;
import org.bic.futsal_booking.Models.BookingResponse;
import org.bic.futsal_booking.Service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/v1/api")
public class BookingController {

    private final BookingService bookingService;

    @Autowired
    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/booking")
    private BookingResponse createBooking(@RequestBody BookingRequest bookingRequest){
        return bookingService.createBooking(bookingRequest);
    }

    @GetMapping("/booking-list")
    private List<BookingListResponse> getBookingListForAdmin(){
        return bookingService.getBookingList();
    }

    @GetMapping("/booking-count")
    private Long getBookingCount(){
        return bookingService.countBookings();
    }
}
