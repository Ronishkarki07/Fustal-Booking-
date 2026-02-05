package org.bic.futsal_booking.Service;

import org.bic.futsal_booking.Entity.Owner;
import org.bic.futsal_booking.Entity.User;
import org.bic.futsal_booking.Models.*;
import org.bic.futsal_booking.Repository.OwnerRepository;

import org.bic.futsal_booking.Repository.UserRepository;
import org.bic.futsal_booking.exception.RestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;

@Service
public class OwnerServiceImpl implements OwnerService {

    final private OwnerRepository ownerRepository;
    final private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    public OwnerServiceImpl(OwnerRepository ownerRepository, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.ownerRepository = ownerRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    @Override
    public OwnerRegistrationResponse registerOwner(OwnerRegistrationRequest ownerRegistrationRequest) {
        if(Objects.equals(ownerRegistrationRequest.getPassword(), ownerRegistrationRequest.getConfirmPassword())){
            Owner owner = new Owner();
            owner.setUserName(ownerRegistrationRequest.getUserName());
            owner.setEmail(ownerRegistrationRequest.getEmail());
            owner.setPhoneNumber(String.valueOf(ownerRegistrationRequest.getPhoneNumber()));
            owner.setAddress(ownerRegistrationRequest.getAddress());
            owner.setPanNumber(ownerRegistrationRequest.getPanNumber());
            owner.setPassword(bCryptPasswordEncoder.encode(ownerRegistrationRequest.getPassword()));
            owner.setCreatedAt(LocalDateTime.now());

            Owner saveOwner = ownerRepository.save(owner);
            OwnerRegistrationResponse ownerRegistrationResponse = new OwnerRegistrationResponse();
            ownerRegistrationResponse.setMessage("Registration Successful");

            return ownerRegistrationResponse;
        }else{
            OwnerRegistrationResponse ownerRegistrationResponse = new OwnerRegistrationResponse();
            ownerRegistrationResponse.setMessage("Password does not match");
            return ownerRegistrationResponse;
        }
    }

    @Override
    public OwnerLoginResponse loginOwner(OwnerLoginRequest ownerLoginRequest) {
        Optional<Owner> optionalOwner = ownerRepository.findByEmail(ownerLoginRequest.getEmail());
        OwnerLoginResponse ownerLoginResponse = new OwnerLoginResponse();

        if(optionalOwner.isPresent()){
            Owner owner = optionalOwner.get();
            if(bCryptPasswordEncoder.matches(ownerLoginRequest.getPassword(), owner.getPassword())){
                ownerLoginResponse.setMessage("Login Successfully");
            }else  {
                throw new RestException("01", "Wrong Password");
            }
        }else  {
            throw new RestException("02", "Wrong Email");
        }
        return new OwnerLoginResponse();
    }


}