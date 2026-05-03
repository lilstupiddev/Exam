package ua.university;

import java.util.List;

public class ClinicScheduleService {
    public long countAppointments(List<Appointment> list) {
        return list.stream().count();
    }
}