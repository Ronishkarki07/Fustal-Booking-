package org.bic.futsal_booking.Service;

import org.bic.futsal_booking.Entity.Booking;
import org.bic.futsal_booking.Entity.User;
import org.bic.futsal_booking.Models.BookingListResponse;
import org.bic.futsal_booking.Models.BookingRequest;
import org.bic.futsal_booking.Models.BookingResponse;
import org.bic.futsal_booking.Repository.BookingRepository;
import org.bic.futsal_booking.Repository.OwnerRepository;
import org.bic.futsal_booking.Repository.UserRepository;
import org.bic.futsal_booking.exception.RestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;

@Service
public class BookingServiceImpl implements BookingService {

    final private BookingRepository bookingRepository;
    final private UserRepository userRepository;


    @Autowired
    public BookingServiceImpl(BookingRepository bookingRepository, UserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
    }

    @Override
    public BookingResponse createBooking(BookingRequest bookingRequest) {
        if(bookingRequest.getPaymentAmount() < 100){
            throw new RestException("01", "Payment amount cannot be less than 100");
        }
        User user = userRepository.findById(bookingRequest.getUserId())
                .orElseThrow(() -> new RestException("06", "User not found"));

        Booking booking = new Booking();
        booking.setRemarks(bookingRequest.getRemarks());
        booking.setPaymentAmount(bookingRequest.getPaymentAmount());
        booking.setBookedAt(LocalDateTime.now());
        booking.setUser(user);

        try {
            String screenshotData = bookingRequest.getPaymentScreenshot();
            if (screenshotData != null && screenshotData.contains(",")) {
                String[] parts = screenshotData.split(",", 2);
                String base64Image = parts[1];
                Base64.getDecoder().decode(base64Image);
                booking.setPaymentScreenshot(base64Image); // just store base64 directly
            } else {
                throw new RestException("03", "Invalid base64 image format");
            }
        } catch (IllegalArgumentException e) {
            throw new RestException("04", "Base64 decoding failed");
        } catch (Exception e) {
            throw new RestException("05", "Unexpected error: " + e.getMessage());
        }

        Booking savedbooking = bookingRepository.save(booking);
        BookingResponse bookingResponse = new BookingResponse();
        bookingResponse.setBookingId(savedbooking.getBookingId());
        bookingResponse.setBookedAt(savedbooking.getBookedAt());
        bookingResponse.setMessage("Booked Successfully");
        bookingResponse.setUserName(user.getUserName());
        return bookingResponse;

    }

    @Override
    public List<BookingListResponse> getBookingList() {
        List<Booking> bookingList = bookingRepository.findAll();
        List<BookingListResponse> bookingListResponses = new ArrayList<>();

        for (Booking booking : bookingList) {
            BookingListResponse bookingListResponse = new BookingListResponse();
            bookingListResponse.setId(booking.getBookingId());
            bookingListResponse.setBookedAt(booking.getBookedAt());
            bookingListResponse.setRemarks(booking.getRemarks());
            bookingListResponse.setPaymentAmount(booking.getPaymentAmount());
            bookingListResponse.setUserName(booking.getUser().getUserName());

            String base64Image = booking.getPaymentScreenshot();
            if (base64Image != null && !base64Image.isEmpty()) {
                String imageData = "data:image/png;base64," + base64Image;
                bookingListResponse.setPaymentScreenshot(imageData);
            } else {
                bookingListResponse.setPaymentScreenshot(null);
            }
            bookingListResponses.add(bookingListResponse);
        }
        return bookingListResponses;

    }

    @Override
    public Long countBookings() {
        return bookingRepository.count();
    }
}
