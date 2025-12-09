/**
 * @author Ryan Haskins
 */
import java.util.*;

class Doctor {
    //Doctor class properties
    private static int nextId = 1;
    private int id;
    private String name;
    private String specialization;
    private Map<String, String> weeklySchedule;
    
    // Doctor constructor
    public Doctor(String name, String specialization) {
        this.id = nextId++;
        this.name = name;
        this.specialization = specialization;
        this.weeklySchedule = new HashMap<>();
    }
    
    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public Map<String, String> getWeeklySchedule() { return weeklySchedule; }
    
    // Setters
    public void setName(String name) { this.name = name; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    
    // Set doctor availability for specific day
    public void setDayAvailability(String day, String hours) {
        if (isValidDay(day)) {
            weeklySchedule.put(day.toLowerCase(), hours);
        }
    }
    
    // Check if doctor is available on specific day
    public boolean isAvailableOnDay(String day) {
        return weeklySchedule.containsKey(day.toLowerCase());
    }
    
    // Get hours for specific day
    public String getHoursForDay(String day) {
        return weeklySchedule.get(day.toLowerCase());
    }
    //method for validating day input
    private boolean isValidDay(String day) {
        //days of the week array
        String[] validDays = {"monday", "tuesday", "wednesday", "thursday", "friday", "saturday", "sunday"};
        //loops through array and makes sure input matches one of the days and returns true if so
        for (String validDay : validDays) {
            if (validDay.equals(day.toLowerCase())) {
                return true;
            }
        }
        return false;
    }
    
    //ToString method for displaying doctor info
    @Override
    public String toString() {
        StringBuilder schedule = new StringBuilder();
        for (Map.Entry<String, String> entry : weeklySchedule.entrySet()) {
            if (schedule.length() > 0) schedule.append(", ");
            schedule.append(entry.getKey()).append(": ").append(entry.getValue());
        }
        return String.format("ID: %d | %s | %s | Schedule: %s", id, name, specialization, schedule.toString());
    }
}