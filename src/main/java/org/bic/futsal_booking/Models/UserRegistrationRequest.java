package org.bic.futsal_booking.Models;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserRegistrationRequest {

    private String userName;

    @NotNull(message = "Email cannot be empty")
    private String email;

    private String phoneNumber;

    private String address;

    private String password;

    private String confirmPassword;

}
