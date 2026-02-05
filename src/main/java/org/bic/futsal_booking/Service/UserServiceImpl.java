package org.bic.futsal_booking.Service;

import org.bic.futsal_booking.Entity.User;
import org.bic.futsal_booking.Models.*;
import org.bic.futsal_booking.Repository.UserRepository;
import org.bic.futsal_booking.exception.RestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{
    final private UserRepository userRepository;
    final private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    public UserServiceImpl(UserRepository userRepository, BCryptPasswordEncoder bCryptPasswordEncoder1) {
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder1;
    }
    @Override
    public UserRegistrationResponse registerUser(UserRegistrationRequest userRegistrationRequest) {
        if(Objects.equals(userRegistrationRequest.getPassword(), userRegistrationRequest.getConfirmPassword())){
            User user = new User();
            user.setUserName(userRegistrationRequest.getUserName());
            user.setAddress(userRegistrationRequest.getAddress());
            user.setEmail(userRegistrationRequest.getEmail());
            user.setPassword(bCryptPasswordEncoder.encode(userRegistrationRequest.getPassword()));
            user.setPhoneNumber(String.valueOf(userRegistrationRequest.getPhoneNumber()));
            user.setCreatedAt(LocalDateTime.now());

            User saveUser = userRepository.save(user);

            UserRegistrationResponse userRegistrationResponse = new UserRegistrationResponse();
            userRegistrationResponse.setId(saveUser.getUserId());
            userRegistrationResponse.setMessage("User Registered Successfully");
            return userRegistrationResponse;
        }else {
            UserRegistrationResponse userRegistrationResponse = new UserRegistrationResponse();
            userRegistrationResponse.setId(null);
            userRegistrationResponse.setMessage("Password Not Match");
            return userRegistrationResponse;
        }
    }

    @Override
    public List<UserListResponse> getAllUsers() {

        List<User> users = userRepository.findAll();
        List<UserListResponse> userListResponses = new ArrayList<>();
        for (User user : users) {
            UserListResponse userListResponse = new UserListResponse();
            userListResponse.setId(user.getUserId());
            userListResponse.setUserName(user.getUserName());
            userListResponse.setAddress(user.getAddress());
            userListResponse.setEmail(user.getEmail());
            userListResponse.setPhoneNumber(user.getPhoneNumber());
            userListResponse.setCreatedAt(user.getCreatedAt());

            userListResponses.add(userListResponse);
        };
        return userListResponses;
    }

    @Override
    public UserLoginResponse loginUser(UserLoginRequest userLoginRequest) {
        Optional<User> optionalUser = userRepository.findByEmail(userLoginRequest.getEmail());
        UserLoginResponse userLoginResponse = new UserLoginResponse();

        if(optionalUser.isPresent()){
            User user = optionalUser.get();
            if (bCryptPasswordEncoder.matches(userLoginRequest.getPassword(), user.getPassword())) {
                userLoginResponse.setMessage("Login Successfully");
                userLoginResponse.setUserId(user.getUserId());
            } else {
                throw new RestException("401", "Wrong Password");
            }
        }else  {
            throw new RestException("401", "Wrong Email");
        }
        return userLoginResponse;

    }

}
