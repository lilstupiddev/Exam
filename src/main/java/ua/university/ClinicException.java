package ua.university;

public class ClinicException extends RuntimeException {
    public ClinicException(String msg) { super(msg); }
}

class ValidationException extends ClinicException {
    public ValidationException(String m) { super(m); }
}