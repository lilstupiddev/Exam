package ua.university;

import java.util.Objects;

public class Patient {
    private final Long id;
    private final String name;

    public Patient(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    @Override public boolean equals(Object o){
        return o instanceof Patient p && Objects.equals(id, p.id);
    }

    @Override public int hashCode() {
        return Objects.hash(id);
    }
}
