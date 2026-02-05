package org.bic.futsal_booking.Models;

import lombok.Data;

@Data
public class UserLoginResponse {
    private Long userId;
    private String message;
}
