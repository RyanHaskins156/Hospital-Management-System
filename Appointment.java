/**
 * @author Ryan Haskins
 */
import java.util.*;

class Appointment {
    //Appointment class properties
    private static int nextId = 1;
    private int id;
    private int patientId;
    private int doctorId;
    private String appointmentDate;
    private String appointmentTime;
    
    // Appointment constructor
    public Appointment(int patientId, int doctorId, String appointmentDate, String appointmentTime) {
        this.id = nextId++;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
    }
    
    // Getters
    public int getId() { return id; }
    public int getPatientId() { return patientId; }
    public int getDoctorId() { return doctorId; }
    public String getAppointmentDate() { return appointmentDate; }
    public String getAppointmentTime() { return appointmentTime; }
    
    //ToString method for displaying appointment info
    @Override
    public String toString() {
        return String.format("| %-12d | %-10d | %-9d | %-15s | %-12s |", id, patientId, doctorId, appointmentDate, appointmentTime);
    }
}