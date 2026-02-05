package org.bic.futsal_booking.Service;


import org.bic.futsal_booking.Entity.TimeSlot;

import java.time.LocalDate;
import java.util.List;

public interface TimeSlotService {
    List<TimeSlot> generateTimeSlots(LocalDate date);
    List<TimeSlot> getAvailableSlotsForDate(LocalDate date);
    TimeSlot bookSlot(Long slotId);

}
