package org.bic.futsal_booking.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "Owner")
public class Owner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ownerId;

    @Column(nullable = false, unique = true)
    private String userName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, unique = true)
    private String phoneNumber;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false, unique = true)
    private String panNumber;

    @Column(nullable = false)
    private String password;

    @Column(name = "created-at")
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "owner")
    private List<TimeSlot> timeSlots;

}
