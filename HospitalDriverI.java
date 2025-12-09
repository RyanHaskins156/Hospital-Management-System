/**
 * @author Ryan Haskins
 */
import java.util.*;

//Hospital Management Driver
public class HospitalDriverI {
    //Scanner and HospitalManagement objects for user input
    private static Scanner scanner = new Scanner(System.in);
    private static HospitalManagement hospital = new HospitalManagement();
    
    public static void main(String[] args) {
        initializeSampleData();
        
        System.out.println("=== Hospital Patient Management System ===");
        System.out.println("System initialized with sample data.");
        
        //Menu for hospital management system
        //While running loop to keep menu running until user exits
        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getMenuChoice();
            
            //Switch case for menu options
            switch (choice) {
                case 1:
                    patientMenu();
                    break;
                case 2:
                    doctorMenu();
                    break;
                case 3:
                    appointmentMenu();
                    break;
                case 4:
                    displayMenu();
                    break;
                case 5:
                    System.out.println("Thank you for using Hospital Management System!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid. Please try again.");
            }
        }
        scanner.close();
    }
        //Display main menu method that will be called in main
    private static void displayMainMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. Patient Management");
        System.out.println("2. Doctor Management");
        System.out.println("3. Appointment Management");
        System.out.println("4. Display Information");
        System.out.println("5. Exit");
        System.out.print("Enter your choice (1-5): ");
    }
    //sample data
    private static void initializeSampleData() {
        Doctor d1 = new Doctor("Dr. Smith", "Cardiology");
        d1.setDayAvailability("monday", "9:00 AM - 5:00 PM");
        d1.setDayAvailability("wednesday", "9:00 AM - 5:00 PM");
        d1.setDayAvailability("friday", "9:00 AM - 3:00 PM");
        
        Doctor d2 = new Doctor("Dr. Johnson", "Neurology");
        d2.setDayAvailability("tuesday", "8:00 AM - 4:00 PM");
        d2.setDayAvailability("thursday", "8:00 AM - 4:00 PM");
        
        Doctor d3 = new Doctor("Dr. Brown", "Pediatrics");
        d3.setDayAvailability("monday", "10:00 AM - 6:00 PM");
        d3.setDayAvailability("tuesday", "10:00 AM - 6:00 PM");
        d3.setDayAvailability("wednesday", "10:00 AM - 6:00 PM");
        
        Doctor d4 = new Doctor("Dr. Davis", "Orthopedics");
        d4.setDayAvailability("thursday", "7:00 AM - 3:00 PM");
        d4.setDayAvailability("friday", "7:00 AM - 3:00 PM");
        
        Doctor d5 = new Doctor("Dr. Wilson", "Dermatology");
        d5.setDayAvailability("monday", "1:00 PM - 9:00 PM");
        d5.setDayAvailability("wednesday", "1:00 PM - 9:00 PM");
        
        //add samples to doctor list
        hospital.addDoctor(d1);
        hospital.addDoctor(d2);
        hospital.addDoctor(d3);
        hospital.addDoctor(d4);
        hospital.addDoctor(d5);
        
        //Patient test data
        Patient p1 = new Patient("John Doe", "123 Main St", "555-1234");
        p1.addCondition("Hypertension");
        
        Patient p2 = new Patient("Jane Smith", "456 Oak Ave", "555-5678");
        p2.addCondition("Diabetes");
        
        Patient p3 = new Patient("Mike Johnson", "789 Pine Rd", "555-9012");
        p3.addCondition("Asthma");
        
        //add samples to patient hashmap
        hospital.addPatient(p1);
        hospital.addPatient(p2);
        hospital.addPatient(p3);
        
        // Add sample appointments
        Appointment apt1 = new Appointment(1, 1, "2025-11-25", "10:00 AM");
        Appointment apt2 = new Appointment(2, 2, "2025-11-26", "2:00 PM");
        hospital.addAppointment(apt1);
        hospital.addAppointment(apt2);
        
        System.out.println("Sample data initialized with HashMap and Stack!");
    }
    
    //Userinput vaildation method with error handling
    private static int getMenuChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            //-1 will be returned if input is invalid
            return -1;
        }
    }
    
    //Patient menu method using similar structure to main menu but with if statements
    private static void patientMenu() {
        System.out.println("\n=== Patient Management ===");
        System.out.println("1. Add New Patient");
        System.out.println("2. Search Patient by ID");
        System.out.println("3. View All Patients");
        System.out.println("4. Update Patient");
        System.out.println("5. Remove Patient");
        System.out.println("6. Back to Main Menu");
        System.out.print("Enter your choice (1-6): ");
        
        int choice = getMenuChoice();
        if(choice == 1) {
            addNewPatient();
        } else if(choice == 2) {
            searchPatient();
        } else if(choice == 3) {
            hospital.displayAllPatients();
        } else if(choice == 4) {
            updatePatient();
        } else if(choice == 5) {
            removePatient();
        } else if(choice == 6) {
            return;
        } else {
            System.out.println("Invalid choice.");
        }
    }
    //Doctor menu is same as patient menu in terms of functionality and structure
    private static void doctorMenu() {
        System.out.println("\n=== Doctor Management ===");
        System.out.println("1. Add New Doctor");
        System.out.println("2. Search Doctor by ID");
        System.out.println("3. Search Doctor by Specialization");
        System.out.println("4. View All Doctors");
        System.out.println("5. Update Doctor");
        System.out.println("6. Remove Doctor");
        System.out.println("7. Back to Main Menu");
        System.out.print("Enter your choice (1-7): ");
        
        int choice = getMenuChoice();
        if(choice == 1) {
            addNewDoctor();
        } else if(choice == 2) {
            searchDoctorById();
        } else if(choice == 3) {
            searchDoctorBySpecialization();
        } else if(choice == 4) {
            hospital.displayAllDoctors();
        } else if(choice == 5) {
            updateDoctor();
        } else if(choice == 6) {
            removeDoctor();
        } else if(choice == 7) {
            return;
        } else {
            System.out.println("Invalid choice.");
        }
    }
    
    //same as above menus
    private static void appointmentMenu() {
        System.out.println("\n=== Appointment Management ===");
        System.out.println("1. Schedule New Appointment");
        System.out.println("2. View All Appointments");
        System.out.println("3. View Recent Appointments (Stack)");
        System.out.println("4. Remove Appointment");
        System.out.println("5. Back to Main Menu");
        System.out.print("Enter your choice (1-5): ");
        
        int choice = getMenuChoice();
        if(choice == 1) {
            scheduleAppointment();
        } else if(choice == 2) {
            hospital.displayAllAppointments();
        } else if(choice == 3) {
            hospital.displayRecentAppointments();
        } else if(choice == 4) {
            removeAppointment();
        } else if(choice == 5) {
            return;
        } else {
            System.out.println("Invalid choice.");
        }
    }
    //Display menu method for displays all information, same as previous menus
    private static void displayMenu() {
        System.out.println("\n=== Display Information ===");
        System.out.println("1. All Patients (Sorted)");
        System.out.println("2. All Doctors");
        System.out.println("3. All Appointments (Sorted)");
        System.out.println("4. Recent Appointments (Stack)");
        System.out.println("5. Ba    ck to Main Menu");
        System.out.print("Enter your choice (1-5): ");
        
        int choice = getMenuChoice();
        if(choice == 1) {
            hospital.displayAllPatients();
        } else if(choice == 2) {
            hospital.displayAllDoctors();
        } else if(choice == 3) {
            hospital.displayAllAppointments();
        } else if(choice == 4) {
            hospital.displayRecentAppointments();
        } else if(choice == 5) {
            return;
        } else {
            System.out.println("Invalid choice.");
        }
    }
    
    //Method for adding new patients
    //user input is taken for patient details and will fill all required fields
    private static void addNewPatient() {
        System.out.println("\n=== Add New Patient ===");
        System.out.print("Enter Patient Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Address: ");
        String address = scanner.nextLine();
        System.out.print("Enter Phone Number: ");
        String phone = scanner.nextLine();
        
        //Create new patient object for storing user input
        Patient patient = new Patient(name, address, phone);
        
        //condition is optional
        System.out.print("Enter condition (optional): ");
        String condition = scanner.nextLine();
        if (!condition.trim().isEmpty()) {
            patient.addCondition(condition);
        }
        //Add patient to hospital's patient list 
        hospital.addPatient(patient);
        System.out.println("Patient Added Successfully! ID: " + patient.getId());
    }
    
    //new Doctor method basically the same as patient method save for schedule input
    private static void addNewDoctor() {
        System.out.println("\n=== Add New Doctor ===");
        System.out.print("Enter Doctor Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Specialization: ");
        String specialization = scanner.nextLine();
        
        Doctor newDoctor = new Doctor(name, specialization);
        //Input for weekly schedule
        System.out.println("Enter doctor's weekly schedule (press Enter with no input to finish):");
        //loops when entering days and hours until user presses enter with no input to get full week availability
        while (true) {
            System.out.print("Enter day of week (e.g., monday): ");
            String day = scanner.nextLine();
            if (day.trim().isEmpty()) {
                break;
            }
            // Validate day input before setting availability
            System.out.print("Enter hours for " + day + " (e.g., 9:00 AM - 5:00 PM): ");
            String hours = scanner.nextLine();
            if (!hours.trim().isEmpty()) {
                newDoctor.setDayAvailability(day, hours);
            }
        }
        //Add new doctor to hospital's doctor list
        hospital.addDoctor(newDoctor);
        System.out.println("Doctor added successfully! ID: " + newDoctor.getId());
    }
    
    //Method for searching doctors by ID calls getDoctorById method for search
    private static void searchDoctorById() {
        System.out.print("Enter Doctor ID to search: ");
        int doctorID = scanner.nextInt();
        scanner.nextLine(); 
        
        //ID entered by user is inserted into getDoctorById method
        Doctor doctor = hospital.getDoctorById(doctorID);
        if (doctor != null) {
            System.out.println("\n=== Doctor Found ===");
            System.out.println(doctor);
        } else {
            //if ID is not found message is displayed
            System.out.println("Doctor not found with ID: " + doctorID);
        }
    }
    
    //Method for searching patients by ID calls getPatientById method for search
    private static void searchPatient() {
        System.out.print("Enter Patient ID to search: ");
        int patientID = scanner.nextInt();
        scanner.nextLine(); 
        
        //ID entered by user is inserted into getPatientById method
        Patient patient = hospital.getPatientById(patientID);
        if (patient != null) {
            System.out.println("\n=== Patient Found ===");
            System.out.println(patient);
        } else {
            //if ID is not found message is displayed
            System.out.println("Patient not found with ID: " + patientID);
        }
    }
    //Method for searching doctors by specialization
    private static void searchDoctorBySpecialization() {
        System.out.print("Enter specialization to search: ");
        String specialization = scanner.nextLine();
        //calls findDoctorsBySpecialization method
        List<Doctor> foundDoctors = hospital.findDoctorsBySpecialization(specialization);
        if (foundDoctors.size() > 0) {
            //returns list of doctors with matching specialization
            System.out.println("\n=== Doctors Found ===");
            for (int i = 0; i < foundDoctors.size(); i++) {
                System.out.println(foundDoctors.get(i));
                System.out.println("------------------------");
            }
        } else {
            //if no doctors found message is displayed
            System.out.println("No doctors found with specialization: " + specialization);
        }
    }
    
    //Method for scheduling new appointments
    private static void scheduleAppointment() {
        //User will enter patient ID, doctor ID and appointment date
        System.out.println("\n=== Schedule Appointment ===");
        System.out.print("Enter Patient ID: ");
        int patientId = scanner.nextInt();
        System.out.print("Enter Doctor ID: ");
        int doctorId = scanner.nextInt();
        scanner.nextLine(); 
        
        // Get and validate appointment date
        String appointmentDate;
        while (true) {
            System.out.print("Enter appointment date (YYYY-MM-DD): ");
            appointmentDate = scanner.next();
            if (HospitalManagement.isValidDate(appointmentDate)) {
                break;
            } else {
                System.out.println("Invalid date format. Please use YYYY-MM-DD (e.g., 2025-12-15)");
            }
        }
        
        // Get appointment time
        System.out.print("Enter appointment time (e.g., 10:00 AM, 2:30 PM): ");
        String appointmentTime = scanner.next();
        scanner.nextLine(); // consume the remaining newline
        
        //Get patient and doctor objects by their IDs
        Patient patient = hospital.getPatientById(patientId);
        Doctor doctor = hospital.getDoctorById(doctorId);
        //patient and doctor must exist to schedule appointment
        if (patient != null && doctor != null) {
            if (hospital.checkDoctorAvailability(doctorId, appointmentDate, appointmentTime)) {
                //user input is entered into new appointment object
                Appointment appointment = new Appointment(patientId, doctorId, appointmentDate, appointmentTime);
                //add the new appointment to the hospital's appointment list
                hospital.addAppointment(appointment);
                System.out.println("Appointment Booked!");
            } else {
                System.out.println("Doctor not available on this date and time!");
            }
        } else {
            //if either doctor or patient doesn't exist message is displayed
            System.out.println("Either the doctor or patient doesn't exist!");
        }
    }
    
    //Method for updating existing patient information
    private static void updatePatient() {
        System.out.print("Enter Patient ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine(); 
        //Get patient object by ID
        Patient patient = hospital.getPatientById(id);
        if (patient == null) {
            System.out.println("Patient with ID " + id + " does not exist.");
            return;
        }
        //Current information on patient is displayed
        System.out.println("Current patient details:");
        System.out.println(patient);
        
        System.out.println("Enter new details (leave blank to keep unchanged):");
        //user will enter new details or leave blank to keep existing info
        System.out.print("Enter new name: ");
        String newName = scanner.nextLine();
        System.out.print("Enter new address: ");
        String newAddress = scanner.nextLine();
        System.out.print("Enter new phone: ");
        String newPhone = scanner.nextLine();
        System.out.print("Enter condition to add (optional): ");
        String newCondition = scanner.nextLine();
        //old information is updated with new info if left blank that info will be left unchanged
        if (!newName.isEmpty()) {
            patient.setName(newName);
        }
        if (!newAddress.isEmpty()) {
            patient.setAddress(newAddress);
        }
        if (!newPhone.isEmpty()) {
            patient.setPhoneNumber(newPhone);
        }
        if (!newCondition.isEmpty()) {
            patient.addCondition(newCondition);
        }
        
        System.out.println("Patient details updated successfully!");
    }
    
    //Method for updating existing doctor information
    private static void updateDoctor() {
        System.out.print("Enter Doctor ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine(); 
        //Get doctor object by ID
        Doctor doctor = hospital.getDoctorById(id);
        if (doctor == null) {
            System.out.println("Doctor with ID " + id + " does not exist.");
            return;
        }
        //Current information on doctor is displayed
        System.out.println("Current doctor details:");
        System.out.println(doctor);
        
        System.out.println("Enter new details (leave blank to keep unchanged):");
        //user will enter new details or leave blank to keep existing info
        System.out.print("Enter new name: ");
        String newName = scanner.nextLine();
        System.out.print("Enter new specialization: ");
        String newSpecialization = scanner.nextLine();
        
        //old information is updated with new info if left blank that info will be left unchanged
        if (!newName.isEmpty()) {
            doctor.setName(newName);
        }
        if (!newSpecialization.isEmpty()) {
            doctor.setSpecialization(newSpecialization);
        }
        
        // Updating weekly schedule
        System.out.println("Update schedule? (y/n): ");
        String updateSchedule = scanner.nextLine();
        if (updateSchedule.toLowerCase().startsWith("y")) {
            System.out.println("Enter new weekly schedule (press Enter with no input to finish):");
            //basically just tosses the old schedule and prompts user to re-enter full week availability
            doctor.getWeeklySchedule().clear(); 
            while (true) {
                System.out.print("Enter day of week (e.g., monday): ");
                String day = scanner.nextLine();
                if (day.trim().isEmpty()) {
                    break;
                }
                System.out.print("Enter hours for " + day + " (e.g., 9:00 AM - 5:00 PM): ");
                String hours = scanner.nextLine();
                if (!hours.trim().isEmpty()) {
                    doctor.setDayAvailability(day, hours);
                }
            }
        }
        
        System.out.println("Doctor details updated successfully!");
    }
    
    //Method for removing existing patient
    private static void removePatient() {
        System.out.print("Enter Patient ID to remove: ");
        int id = scanner.nextInt();
        scanner.nextLine(); 
        
        //Get patient object by ID to confirm before removal
        Patient patient = hospital.getPatientById(id);
        if (patient == null) {
            System.out.println("Patient with ID " + id + " does not exist.");
            return;
        }
        
        //Display patient details and confirm removal
        System.out.println("Patient to be removed:");
        System.out.println(patient);
        System.out.print("Are you sure you want to remove this patient? (y/n): ");
        String confirmation = scanner.nextLine();
        
        if (confirmation.toLowerCase().startsWith("y")) {
            if (hospital.removePatient(id)) {
                System.out.println("Patient removed successfully!");
                System.out.println("Note: Any appointments for this patient have also been removed.");
            } else {
                System.out.println("Failed to remove patient.");
            }
        } else {
            System.out.println("Patient removal cancelled.");
        }
    }
    
    //Method for removing existing doctor
    private static void removeDoctor() {
        System.out.print("Enter Doctor ID to remove: ");
        int id = scanner.nextInt();
        scanner.nextLine(); 
        
        //Get doctor object by ID to confirm before removal
        Doctor doctor = hospital.getDoctorById(id);
        if (doctor == null) {
            System.out.println("Doctor with ID " + id + " does not exist.");
            return;
        }
        
        //Display doctor details and confirm removal
        System.out.println("Doctor to be removed:");
        System.out.println(doctor);
        System.out.print("Are you sure you want to remove this doctor? (y/n): ");
        String confirmation = scanner.nextLine();
        
        if (confirmation.toLowerCase().startsWith("y")) {
            if (hospital.removeDoctor(id)) {
                System.out.println("Doctor removed successfully!");
                System.out.println("Note: Any appointments for this doctor have also been removed.");
            } else {
                System.out.println("Failed to remove doctor.");
            }
        } else {
            System.out.println("Doctor removal cancelled.");
        }
    }
    
    //Method for removing appointment by ID with confirmation
    private static void removeAppointment() {
        System.out.print("Enter Appointment ID to remove: ");
        int appointmentId = scanner.nextInt();
        scanner.nextLine();
        
        //Find and display appointment details before removal
        Appointment appointmentToRemove = null;
        for (Appointment apt : hospital.getAllAppointments()) {
            if (apt.getId() == appointmentId) {
                appointmentToRemove = apt;
                break;
            }
        }
        
        if (appointmentToRemove == null) {
            System.out.println("Appointment with ID " + appointmentId + " not found.");
            return;
        }
        
        //Display appointment details and confirm removal
        System.out.println("Appointment to be removed:");
        System.out.println(appointmentToRemove);
        System.out.print("Are you sure you want to remove this appointment? (y/n): ");
        String confirmation = scanner.nextLine();
        
        if (confirmation.toLowerCase().startsWith("y")) {
            if (hospital.removeAppointment(appointmentId)) {
                System.out.println("Appointment removed successfully!");
            } else {
                System.out.println("Failed to remove appointment.");
            }
        } else {
            System.out.println("Appointment removal cancelled.");
        }
    }
}