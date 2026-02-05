package org.bic.futsal_booking.Controller;


import org.bic.futsal_booking.Models.*;
import org.bic.futsal_booking.Service.OwnerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/api")
public class OwnerController {

    private final OwnerService ownerService;

    @Autowired
    public OwnerController(OwnerService ownerService) {
        this.ownerService = ownerService;
    }

    @PostMapping("/owner-register")
    private OwnerRegistrationResponse ownerRegistrationResponse(@RequestBody OwnerRegistrationRequest ownerRegistrationRequest){
        return ownerService.registerOwner(ownerRegistrationRequest);
    }
    @PostMapping("/owner-login")
    private OwnerLoginResponse userLogin(@RequestBody OwnerLoginRequest ownerLoginRequest){
        return ownerService.loginOwner(ownerLoginRequest);
    }

}
