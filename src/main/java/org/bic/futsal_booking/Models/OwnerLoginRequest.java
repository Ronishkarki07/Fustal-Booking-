package org.bic.futsal_booking.Models;

import lombok.Data;

@Data
public class OwnerLoginRequest {

    private  String email;
    private  String password;
}
