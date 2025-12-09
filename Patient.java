/**
 * @author Ryan Haskins
 */
import java.util.*;

class Patient {
    //Patient class properties
    private static int nextId = 1;
    private int id;
    private String name;
    private String address;
    private String phoneNumber;
    private List<String> conditions;
    
    // Patient constructor
    public Patient(String name, String address, String phoneNumber) {
        this.id = nextId++;
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.conditions = new ArrayList<>();
    }
    
    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getPhoneNumber() { return phoneNumber; }
    public List<String> getConditions() { return conditions; }
    
    // Setters for updating patient info
    public void setName(String name) { this.name = name; }
    public void setAddress(String address) { this.address = address; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    
    // Method to add a medical condition to existing patient
    public void addCondition(String condition) {
        if(condition != null && !condition.trim().isEmpty()) {
            conditions.add(condition);
        }
    }
    
    //ToString method for displaying patient info
    @Override
    public String toString() {
        return String.format("ID: %d | %s | %s | %s | Conditions: %s",  id, name, address, phoneNumber, conditions.toString());
    }
}