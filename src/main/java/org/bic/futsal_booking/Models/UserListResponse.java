package org.bic.futsal_booking.Models;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class  UserListResponse {
     private Long id;
     private String userName;
     private String phoneNumber;
     private String address;
     private String email;
     private LocalDateTime createdAt;
}
