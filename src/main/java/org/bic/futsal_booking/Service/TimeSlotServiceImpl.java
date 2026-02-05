package org.bic.futsal_booking.Service;


import org.bic.futsal_booking.Entity.SlotStatus;
import org.bic.futsal_booking.Entity.TimeSlot;
import org.bic.futsal_booking.Repository.TimeSlotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class TimeSlotServiceImpl implements TimeSlotService {

    final private TimeSlotRepository timeSlotRepository;

    @Autowired
    public TimeSlotServiceImpl(TimeSlotRepository timeSlotRepository) {
        this.timeSlotRepository = timeSlotRepository;
    }

    @Override
    public List<TimeSlot> generateTimeSlots(LocalDate date) {
        List<TimeSlot> slots = new ArrayList<>();
        LocalTime start = LocalTime.of(6, 0);
        LocalTime end = LocalTime.of(22, 0);

        while (start.isBefore(end)) {
            LocalTime slotEnd = start.plusHours(1);

            TimeSlot slot = TimeSlot.builder()
                    .date(date)
                    .startTime(start)
                    .endTime(slotEnd)
                    .status(SlotStatus.AVAILABLE)
                    .build();

            slots.add(slot);
            start = slotEnd;
        }

        return timeSlotRepository.saveAll(slots);
    }

    @Override
    public List<TimeSlot> getAvailableSlotsForDate(LocalDate date) {
        return timeSlotRepository.findByDateAndStatus(date.atStartOfDay(), SlotStatus.AVAILABLE);
    }

    @Override
    public TimeSlot bookSlot(Long slotId) {
        TimeSlot slot = timeSlotRepository.findById(slotId)
                .orElseThrow(() -> new RuntimeException("Slot not found"));

        if (slot.getStatus() == SlotStatus.BOOKED) {
            throw new RuntimeException("Slot already booked");
        }

        slot.setStatus(SlotStatus.BOOKED);
        return timeSlotRepository.save(slot);
    }
}
