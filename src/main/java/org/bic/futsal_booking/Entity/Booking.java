package org.bic.futsal_booking.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "Booking")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingId;

    @Column(name = "booked-at", nullable = false)
    private LocalDateTime bookedAt;

    private String remarks;

    @Column(nullable = false, name = "Payment-Amount")
    private double paymentAmount;

    @Lob
    @Column(name = "Payment")
    private String paymentScreenshot;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "timeslot_id", nullable = false)
    private TimeSlot timeSlot;
}
