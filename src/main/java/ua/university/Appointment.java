package ua.university;

import java.util.Objects;

public class Appointment {
    private final Long id;
    private final Doctor doctor;
    private final Patient patient;
    private final TimeSlot slot;
    private AppointmentStatus status;

    public Appointment(Long id, Doctor d, Patient p, TimeSlot s) {
        this.id = id;
        this.doctor = d;
        this.patient = p;
        this.slot = s;
        this.status = AppointmentStatus.CREATED;
    }

    public void confirm() {
        status = AppointmentStatus.CONFIRMED;
    }

    public void cancel(){
        if (status == AppointmentStatus.COMPLETED)
            throw new RuntimeException("Invalid transition");
        status = AppointmentStatus.CANCELLED;
    }

    public void complete() {
        if (status != AppointmentStatus.CONFIRMED)
            throw new RuntimeException("Invalid transition");
        status = AppointmentStatus.COMPLETED;
    }

    public AppointmentStatus getStatus() { return status; }
    public Doctor getDoctor() { return doctor; }
    public TimeSlot getSlot() { return slot; }

    @Override public boolean equals(Object o){
        return o instanceof Appointment a && Objects.equals(id, a.id);
    }

    @Override public int hashCode() {
        return Objects.hash(id);
    }

}
