package ua.university;

import java.util.Objects;

public class Doctor {
    private final Long id;
    private final String name;

    public Doctor(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    @Override public boolean equals(Object o){
        return o instanceof Doctor d && Objects.equals(id, d.id);
    }

    @Override public int hashCode() {
        return Objects.hash(id);
    }
}
