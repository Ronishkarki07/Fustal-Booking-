package org.bic.futsal_booking.Models;

import lombok.Data;

@Data
public class UserLoginRequest {

    private String email;
    private String password;

}
