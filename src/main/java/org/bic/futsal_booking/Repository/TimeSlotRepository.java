package org.bic.futsal_booking.Repository;

import org.bic.futsal_booking.Entity.SlotStatus;
import org.bic.futsal_booking.Entity.TimeSlot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TimeSlotRepository extends JpaRepository<TimeSlot, Long> {
    List<TimeSlot> findByDateAndStatus(LocalDateTime Date, SlotStatus status);
}
