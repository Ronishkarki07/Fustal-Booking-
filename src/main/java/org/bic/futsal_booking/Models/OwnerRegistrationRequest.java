package org.bic.futsal_booking.Models;


import lombok.Data;

@Data
public class OwnerRegistrationRequest {
    private String userName;
    private String email;
    private String phoneNumber;
    private String address;
    private String panNumber;
    private String password;
    private String confirmPassword;

}
