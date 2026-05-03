package ua.university;
import java.util.List;

public class AppointmentService {
    private final List<Appointment> appointments;

    public AppointmentService(List<Appointment> list) {
        this.appointments = list;
    }

    public void create(Appointment a){
        if (a.getSlot().isPast()){
            throw new ValidationException("Місце на прийом пропущено");
        }

        boolean taken = appointments.stream()
                .anyMatch(x -> x.getDoctor().equals(a.getDoctor())
                    && x.getSlot().getStart().equals(a.getSlot().getStart()));

        if (taken) throw new ValidationException("Місце на прийом зайнято");

        appointments.add(a);
    }

    public List<Appointment> getConfirmedSorted() {
        return appointments.stream()
                .filter(a -> a.getStatus() == AppointmentStatus.CONFIRMED)
                .sorted((a,b)->a.getSlot().getStart().compareTo(b.getSlot().getStart()))
                .toList();
    }
}
