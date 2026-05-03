package ua.university;

import java.time.LocalDateTime;

public class TimeSlot {

    private final LocalDateTime start;

    public TimeSlot(LocalDateTime start) {
        this.start = start;
    }

    public boolean isPast(){
        return start.isBefore(LocalDateTime.now());
    }

    public LocalDateTime getStart(){
        return start;
    }
}
