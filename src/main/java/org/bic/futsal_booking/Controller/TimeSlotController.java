package org.bic.futsal_booking.Controller;

import lombok.Data;
import org.bic.futsal_booking.Entity.TimeSlot;
import org.bic.futsal_booking.Repository.TimeSlotRepository;
import org.bic.futsal_booking.Service.TimeSlotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

@RestController
@RequestMapping("/v1/api")
public class TimeSlotController {

    private final TimeSlotService timeSlotService;

    @Autowired
    public TimeSlotController(TimeSlotService timeSlotService) {
        this.timeSlotService = timeSlotService;
    }

    @PostMapping("/generate")
    public List<TimeSlot> getTimeSlots(@RequestParam String date){
        LocalDate localDate = LocalDate.parse(date);
        return timeSlotService.generateTimeSlots(localDate);
    }

    @GetMapping("/available")
    public List<TimeSlot> getAvailableTimeSlots(@RequestParam String date){
        LocalDate localDate = LocalDate.parse(date);
        return timeSlotService.getAvailableSlotsForDate(localDate);
    }

    @PostMapping("/book/{id}")
    public TimeSlot bookSlot(@PathVariable Long id){
        return timeSlotService.bookSlot(id);
    }
}
