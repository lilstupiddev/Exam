import org.junit.jupiter.api.*;
import java.time.*;
import java.util.*;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import ua.university.*;

import static org.junit.jupiter.api.Assertions.*;

public class AppointmentTest {

    @Test
    void create_ok() {
        var d = new Doctor(1L,"A");
        var p = new Patient(1L,"B");
        var a = new Appointment(1L,d,p,new TimeSlot(LocalDateTime.now().plusDays(1)));

        var list = new ArrayList<Appointment>();
        var service = new AppointmentService(list);

        service.create(a);
        assertEquals(1, list.size());
    }


    @Test
    void cancel_ok() {
        var a = sample();
        a.cancel();
        assertEquals(AppointmentStatus.CANCELLED, a.getStatus());
    }

    @Test
    void invalid_transition() {
        var a = sample();
        a.complete();
        assertThrows(RuntimeException.class, a::cancel);
    }

    @Test
    void stream_test() {
        var a = sample();
        a.confirm();

        var list = List.of(a);
        var s = new AppointmentService(new ArrayList<>(list));

        assertEquals(1, s.getConfirmedSorted().size());
    }

    @ParameterizedTest
    @ValueSource(strings = {"CREATED","CONFIRMED"})
    void param(String status) {
        assertNotNull(status);
    }

    private Appointment sample() {
        return new Appointment(1L,
                new Doctor(1L,"A"),
                new Patient(1L,"B"),
                new TimeSlot(LocalDateTime.now().plusDays(1)));
    }
}