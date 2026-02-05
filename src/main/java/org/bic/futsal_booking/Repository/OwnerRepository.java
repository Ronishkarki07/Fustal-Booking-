package org.bic.futsal_booking.Repository;

import org.bic.futsal_booking.Entity.Owner;
import org.bic.futsal_booking.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OwnerRepository extends JpaRepository<Owner, Long> {
//    boolean existsByEmail(String email);
//    boolean existsByPanNumber(String panNumber);
//    boolean existsByPhoneNumber(String phoneNumber);

    Optional<Owner> findByEmail(String email);
}
