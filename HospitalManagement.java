/**
 * @author Ryan Haskins
 */
import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.DayOfWeek;

class HospitalManagement {
    //Hashmap for storing patients with integer keys
    private HashMap<Integer, Patient> patients;  
    //ArrayList for storing doctors and appointments
    private ArrayList<Doctor> doctors;
    private ArrayList<Appointment> appointments;
    //Stack for tracking most recently made appointments
    private Stack<Appointment> recentAppointments;  
    
    //constructor for above datastructures
    public HospitalManagement() {
        patients = new HashMap<Integer, Patient>();
        doctors = new ArrayList<Doctor>();
        appointments = new ArrayList<Appointment>();
        recentAppointments = new Stack<Appointment>();
    }
    
    //Methods for adding patients, doctors and appointments
    public void addPatient(Patient patient) {
        patients.put(patient.getId(), patient); 
    }
    
    public void addDoctor(Doctor doctor) {
        doctors.add(doctor);
    }
    
    public void addAppointment(Appointment appointment) {
        appointments.add(appointment);
        recentAppointments.push(appointment);  
    }
    

    
    //Method for removing patient
    public boolean removePatient(int patientId) {
        //removes selected patient ID from hashmap
        Patient removedPatient = patients.remove(patientId);
        //checks if patient ID was removed or existed in the first place
        if (removedPatient != null) {
            //any appointments made with this patient ID will be removed as well
            appointments.removeIf(appointment -> appointment.getPatientId() == patientId);
            // Remove from recent appointments stack
            Stack<Appointment> tempStack = new Stack<>();
            while (!recentAppointments.isEmpty()) {
                Appointment apt = recentAppointments.pop();
                if (apt.getPatientId() != patientId) {
                    tempStack.push(apt);
                }
            }
            // Restore the remaining appointments back to the recentAppointments stack
            while (!tempStack.isEmpty()) {
                recentAppointments.push(tempStack.pop());
            }
            return true;
        }
        return false;
    }
    //Method for removing doctor
    public boolean removeDoctor(int doctorId) {
        //varible to hold removed doctor
        Doctor removedDoctor = null;
        //for loop to search through all doctors to find matching ID
        for (int i = 0; i < doctors.size(); i++) {
            if (doctors.get(i).getId() == doctorId) {
                removedDoctor = doctors.remove(i);
                break;
            }
        }
        //checks if doctor ID was removed or existed in the first place
        if (removedDoctor != null) {
            // Remove any appointments associated with this doctor
            appointments.removeIf(appointment -> appointment.getDoctorId() == doctorId);
            //all this is the same as patient removal but for doctors
            Stack<Appointment> tempStack = new Stack<>();
            while (!recentAppointments.isEmpty()) {
                Appointment apt = recentAppointments.pop();
                if (apt.getDoctorId() != doctorId) {
                    tempStack.push(apt);
                }
            }
            while (!tempStack.isEmpty()) {
                recentAppointments.push(tempStack.pop());
            }
            return true;
        }
        return false;
    }
    //Method for removing appointment
        public boolean removeAppointment(int appointmentId) {
        // Remove from appointments ArrayList
        for (int i = 0; i < appointments.size(); i++) {
            if (appointments.get(i).getId() == appointmentId) {
                appointments.remove(i);
                
                //This works the same as previous two methods for removal but for appointments
                Stack<Appointment> tempStack = new Stack<>();
                while (!recentAppointments.isEmpty()) {
                    Appointment apt = recentAppointments.pop();
                    if (apt.getId() != appointmentId) {
                        tempStack.push(apt);
                    }
                }
                while (!tempStack.isEmpty()) {
                    recentAppointments.push(tempStack.pop());
                }
                return true;
            }
        }
        return false;
    }
    
    //getter methods for patient and doctor by ID
    public Patient getPatientById(int id) {
        return patients.get(id);  
    }
    
    public Doctor getDoctorById(int id) {
        // For loop will search through all doctors to find matching ID
        for (Doctor doctor : doctors) {
            if (doctor.getId() == id) {
                return doctor;
            }
        }
        return null;
    }
    //getter methods for all doctors and appointments
    public List<Doctor> getAllDoctors() {
        return doctors;
    }
    
    public List<Appointment> getAllAppointments() {
        return appointments;
    }
    // Check if a doctor is available at a given date and time
    public boolean checkDoctorAvailability(int doctorId, String appointmentDate, String appointmentTime) {
        // First check if doctor works on that day of the week
        Doctor doctor = getDoctorById(doctorId);
        if (doctor == null) {
            return false;
        }
        
        // Convert appointment date to day of week
        String dayOfWeek = getDayOfWeek(appointmentDate);
        if (!doctor.isAvailableOnDay(dayOfWeek)) {
            return false; // Doctor doesn't work on this day
        }
        
        // Then check if doctor already has an appointment on that specific date and time
        for (Appointment appointment : appointments) {
            // If an appointment exists for that doctor on that date and time return false
            if (appointment.getDoctorId() == doctorId && 
                appointment.getAppointmentDate().equals(appointmentDate) &&
                appointment.getAppointmentTime().equals(appointmentTime)) {
                return false;
            }
        }
        return true;
    }
    
    //Method for converting date string to day of week
    private String getDayOfWeek(String dateString) {
        try {
            //takes date string and converts to LocalDate object to get the actual day on that date
            //for example 2025-12-01 would return Monday
            LocalDate date = LocalDate.parse(dateString, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            DayOfWeek dayOfWeek = date.getDayOfWeek();
            return dayOfWeek.toString().toLowerCase();
            //if conversion fails empty string is returned
        } catch (Exception e) {
            return ""; 
        }
    }
    
    //Display method for all patients
    public void displayAllPatients() {
        System.out.println("\n=== All Patients ===");
        //if no patients message will be displayed
        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
        } else {
            //Converts hashmap to arrayList so patient list can be sorted A-Z
            List<Patient> sortedPatients = new ArrayList<>(patients.values());
            insertionSortByName(sortedPatients);
            //converted list is displayed with for loop
            for (Patient patient : sortedPatients) {
                System.out.println(patient);
            }
        }
    }
    
    //Insertion sort method for sorting patients A-Z by name
    private void insertionSortByName(List<Patient> patientList) {
        //Starts at index 1 assume index 0 is sorted
        for (int i = 1; i < patientList.size(); i++) {
            //Current element gets stored as key
            Patient key = patientList.get(i);
            //Compare key to elements before it
            int j = i - 1;
            //shifts elements until correct position for key is found, elements are shifted to the right
            while (j >= 0 && patientList.get(j).getName().compareToIgnoreCase(key.getName()) > 0) {
                //shift element to the right
                patientList.set(j + 1, patientList.get(j));
                j--;
            }
            //insert key in correct position
            patientList.set(j + 1, key);
        }
    }
    
    //Insertion sort method for sorting appointments by date (chronological order)
    private void insertionSortByDate(List<Appointment> appointmentList) {
        //Starts at index 1 assume index 0 is sorted
        for (int i = 1; i < appointmentList.size(); i++) {
            //Current element gets stored as key
            Appointment key = appointmentList.get(i);
            //Compare key to elements before it
            int j = i - 1;
            //shifts elements until correct position for key is found (earliest dates first)
            while (j >= 0 && appointmentList.get(j).getAppointmentDate().compareTo(key.getAppointmentDate()) > 0) {
                //shift element to the right
                appointmentList.set(j + 1, appointmentList.get(j));
                j--;
            }
            //insert key in correct position
            appointmentList.set(j + 1, key);
        }
    }
    
    //Display method for all doctors
    public void displayAllDoctors() {
        System.out.println("\n=== All Doctors ===");
        if (doctors.isEmpty()) {
            System.out.println("No doctors registered.");
            return;
        }
        System.out.println("+------------+-------------------+--------------------+");
        System.out.println("| Doctor ID  | Name              | Specialization     |");
        System.out.println("+------------+-------------------+--------------------+");
        for (Doctor doctor : doctors) {
            System.out.println(doctor);
            System.out.println("+------------+-------------------+--------------------+");
        }
    }
    
    //Display method for all appointments (sorted by date)
    public void displayAllAppointments() {
        System.out.println("\n=== All Appointments ===");
        if (appointments.size() == 0) {
            System.out.println("No appointments scheduled.");
        } else {
            // Create a copy and sort by date
            List<Appointment> sortedAppointments = new ArrayList<>(appointments);
            insertionSortByDate(sortedAppointments);
            
            System.out.println("+-------------+------------+-----------+-----------------+--------------+");
            System.out.println("| Appointment | Patient ID | Doctor ID | Date            | Time         |");
            System.out.println("+-------------+------------+-----------+-----------------+--------------+");
            for(Appointment apt : sortedAppointments) {
                System.out.println(apt);
            }
        }
    }
    
    //Display method for recent appointments using a stack
    public void displayRecentAppointments() {
        System.out.println("\n=== Recent Appointments (Stack) ===");
        //if no recent appointments message will be displayed
        if (recentAppointments.isEmpty()) {
            System.out.println("No recent appointments.");
            return;
        }
        //Temporary stack to hold appointments while displaying
        Stack<Appointment> temp = new Stack<>();
        //Pop from recentAppointments stack, display it, and push to temp stack
        while (!recentAppointments.isEmpty()) {
            Appointment apt = recentAppointments.pop();
            System.out.println(apt);
            System.out.println("------------------------");
            temp.push(apt);
        }
        //once display is completed restore recentAppointments back to original state
        while (!temp.isEmpty()) {
            recentAppointments.push(temp.pop());
        }
    }
    
    //Find doctor by ID method
    public Doctor findDoctorById(int doctorID) {
        for(Doctor doc : doctors) {
            if(doc.getId() == doctorID) {
                return doc;
            }
        }
        return null;
    }
    
    //Find doctors by specialization method
    public List<Doctor> findDoctorsBySpecialization(String specialization) {
        List<Doctor> result = new ArrayList<Doctor>();
        //searches through all doctors for matching specialization (case-insensitive)
        for(Doctor d : doctors) {
            if(d.getSpecialization().toLowerCase().equals(specialization.toLowerCase())) {
                result.add(d);
            }
        }
        return result;
    }

    // Check if date is in YYYY-MM-DD format
    public static boolean isValidDate(String date) {
        //checks if date is null or empty after removing all leading and trailing spaces
        if (date == null || date.trim().isEmpty()) {
            //if it is null or empty, false is returned
            return false;
        }
        //regex pattern matching to make sure that date is in correct format
        return date.matches("\\d{4}-\\d{2}-\\d{2}");
    }
    
    // Check if age is between 0 and 123 (longest living human was 122.5 years)
    public static boolean isValidAge(String ageStr) {
        try {
            int age = Integer.parseInt(ageStr.trim());
            return age >= 0 && age <= 123;
        } catch (NumberFormatException e) {
            return false;
        }
    }

}