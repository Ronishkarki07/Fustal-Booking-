package org.bic.futsal_booking.Controller;


import org.bic.futsal_booking.Models.*;
import org.bic.futsal_booking.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/v1/api")
public class UserController {

    final private UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/user-register")
    public UserRegistrationResponse userRegister(@RequestBody UserRegistrationRequest userRegistrationRequest) {
        return userService.registerUser(userRegistrationRequest);
    }

    @GetMapping("/user-info")
    List<UserListResponse> getUserListForAdmin(){
        return userService.getAllUsers();
    }

    @PostMapping("/user-login")
    private UserLoginResponse userLogin(@RequestBody UserLoginRequest userLoginRequest){
        return userService.loginUser(userLoginRequest);
    }
}
