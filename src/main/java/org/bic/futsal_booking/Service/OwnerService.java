package org.bic.futsal_booking.Service;

import org.bic.futsal_booking.Models.*;


public interface OwnerService {
    public OwnerRegistrationResponse registerOwner(OwnerRegistrationRequest ownerRegistrationRequest);
    public OwnerLoginResponse loginOwner(OwnerLoginRequest ownerLoginRequest);

}
