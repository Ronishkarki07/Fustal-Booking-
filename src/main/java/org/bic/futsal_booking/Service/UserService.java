package org.bic.futsal_booking.Service;

import org.bic.futsal_booking.Models.*;

import java.util.List;

public interface UserService {
    public UserRegistrationResponse registerUser(UserRegistrationRequest userRegistrationRequest);
    List<UserListResponse> getAllUsers();
    UserLoginResponse loginUser(UserLoginRequest userLoginRequest);
}
