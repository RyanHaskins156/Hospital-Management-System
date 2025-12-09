/**
 * @author Ryan Haskins
 * JUnit tests for Hospital Management System
 */
import java.util.*;
import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

public class HospitalSystemTests {
    
    private HospitalManagement hospital;
    
    @Before
    public void setUp() {
        hospital = new HospitalManagement();
    }
    
    // Patient Tests
    @Test
    public void testPatientCreation() {
        Patient p = new Patient("John Doe", "123 Main St", "555-1234");
        
        assertEquals("John Doe", p.getName());
        assertEquals("123 Main St", p.getAddress());
        assertEquals("555-1234", p.getPhoneNumber());
        assertTrue(p.getId() > 0);
    }
    
    @Test
    public void testPatientSetters() {
        Patient p = new Patient("Jane", "Old Address", "111-1111");
        p.setName("Jane Smith");
        p.setAddress("New Address");
        p.setPhoneNumber("222-2222");
        
        assertEquals("Jane Smith", p.getName());
        assertEquals("New Address", p.getAddress());
        assertEquals("222-2222", p.getPhoneNumber());
    }
    
    @Test
    public void testPatientConditions() {
        Patient p = new Patient("Test", "Test", "Test");
        p.addCondition("Diabetes");
        p.addCondition("Hypertension");
        
        assertEquals(2, p.getConditions().size());
        assertTrue(p.getConditions().contains("Diabetes"));
        assertTrue(p.getConditions().contains("Hypertension"));
    }
    
    @Test
    public void testPatientIdGeneration() {
        Patient p1 = new Patient("Patient1", "Address1", "111");
        Patient p2 = new Patient("Patient2", "Address2", "222");
        
        assertNotEquals(p1.getId(), p2.getId());
        assertTrue(p1.getId() > 0);
        assertTrue(p2.getId() > 0);
    }
    
    // Doctor Tests
    @Test
    public void testDoctorCreation() {
        Doctor d = new Doctor("Dr. Smith", "Cardiology");
        
        assertEquals("Dr. Smith", d.getName());
        assertEquals("Cardiology", d.getSpecialization());
        assertTrue(d.getId() > 0);
    }
    
    @Test
    public void testDoctorAvailability() {
        Doctor d = new Doctor("Dr. Test", "Test");
        d.setDayAvailability("Monday", "9:00 AM - 5:00 PM");
        d.setDayAvailability("Tuesday", "6:00 PM - 8:00 PM");
        
        assertEquals(2, d.getWeeklySchedule().size());
        assertTrue(d.isAvailableOnDay("Monday"));
        assertEquals("9:00 AM - 5:00 PM", d.getHoursForDay("Monday"));
    }
    
    @Test
    public void testDoctorIdGeneration() {
        Doctor d1 = new Doctor("Doctor1", "Spec1");
        Doctor d2 = new Doctor("Doctor2", "Spec2");
        
        assertNotEquals(d1.getId(), d2.getId());
        assertTrue(d1.getId() > 0);
        assertTrue(d2.getId() > 0);
    }
    
    // Appointment Tests
    @Test
    public void testAppointmentCreation() {
        Appointment apt = new Appointment(1, 2, "2025-12-15", "10:00 AM");
        
        assertEquals(1, apt.getPatientId());
        assertEquals(2, apt.getDoctorId());
        assertEquals("2025-12-15", apt.getAppointmentDate());
        assertEquals("10:00 AM", apt.getAppointmentTime());
        assertTrue(apt.getId() > 0);
    }
    
    @Test
    public void testAppointmentIdGeneration() {
        Appointment apt1 = new Appointment(1, 1, "2025-12-01", "9:00 AM");
        Appointment apt2 = new Appointment(2, 2, "2025-12-02", "2:00 PM");
        
        assertNotEquals(apt1.getId(), apt2.getId());
        assertTrue(apt1.getId() > 0);
        assertTrue(apt2.getId() > 0);
    }
    
    // HospitalManagement Tests
    @Test
    public void testAddAndRetrievePatient() {
        Patient p = new Patient("Test Patient", "Test Address", "555-0000");
        hospital.addPatient(p);
        
        Patient retrieved = hospital.getPatientById(p.getId());
        assertNotNull(retrieved);
        assertEquals("Test Patient", retrieved.getName());
    }
    
    @Test
    public void testAddAndRetrieveDoctor() {
        Doctor d = new Doctor("Test Doctor", "Test Specialty");
        hospital.addDoctor(d);
        
        Doctor retrieved = hospital.getDoctorById(d.getId());
        assertNotNull(retrieved);
        assertEquals("Test Doctor", retrieved.getName());
    }
    
    @Test
    public void testAddAppointment() {
        Appointment apt = new Appointment(1, 1, "2025-12-10", "11:00 AM");
        hospital.addAppointment(apt);
        
        assertEquals(1, hospital.getAllAppointments().size());
        assertEquals(apt.getId(), hospital.getAllAppointments().get(0).getId());
    }
    
    @Test
    public void testDoctorAvailabilityCheck() {
        Appointment apt = new Appointment(1, 1, "2025-12-20", "3:00 PM");
        hospital.addAppointment(apt);
        
        assertFalse(hospital.checkDoctorAvailability(1, "2025-12-20", "3:00 PM"));
        assertTrue(hospital.checkDoctorAvailability(1, "2025-12-20", "4:00 PM"));
        assertTrue(hospital.checkDoctorAvailability(1, "2025-12-21", "3:00 PM"));
    }
    
    @Test
    public void testFindDoctorsBySpecialization() {
        Doctor d1 = new Doctor("Dr. Heart", "Cardiology");
        Doctor d2 = new Doctor("Dr. Brain", "Neurology");
        Doctor d3 = new Doctor("Dr. Heart2", "Cardiology");
        
        hospital.addDoctor(d1);
        hospital.addDoctor(d2);
        hospital.addDoctor(d3);
        
        List<Doctor> cardiologists = hospital.findDoctorsBySpecialization("Cardiology");
        assertEquals(2, cardiologists.size());
    }
    
    @Test
    public void testRecentAppointmentsStack() {
        Appointment apt1 = new Appointment(1, 1, "2025-12-01", "1:00 PM");
        Appointment apt2 = new Appointment(2, 2, "2025-12-02", "4:00 PM");
        
        hospital.addAppointment(apt1);
        hospital.addAppointment(apt2);
        
        // Test that displayRecentAppointments doesn't throw an exception
        hospital.displayRecentAppointments();
        // If we get here without exception, test passes
        assertTrue(true);
    }
}
