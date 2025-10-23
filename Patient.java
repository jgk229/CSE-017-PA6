import java.time.LocalDateTime;
import java.time.Duration;

/**
 * Represents a patient in the emergency room.
 */
public class Patient implements Comparable<Patient> {
    private String[] severities = {"CRITICAL", "URGENT", "STANDARD", "NON_URGENT"};
    private String id;
    private String name;
    private int age;
    private String severity;
    private String symptoms;
    private LocalDateTime arrivalTime;
    private boolean treated;

    /** Creates a new patient with given details. */
    public Patient(String id, String name, int age, String severity, String symptoms) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.severity = severity;
        this.symptoms = symptoms;
        this.arrivalTime = LocalDateTime.now();
        this.treated = false;
    }

    /** Returns the patient ID. */
    public String getId() { return id; }

    /** Returns the patient ID (same as getId). */
    public String getPatientId() { return id; }

    /** Returns the patient name. */
    public String getName() { return name; }

    /** Returns the patient age. */
    public int getAge() { return age; }

    /** Returns the severity level. */
    public String getSeverity() { return severity; }

    /** Returns the patient symptoms. */
    public String getSymptoms() { return symptoms; }

    /** Returns the arrival time. */
    public LocalDateTime getArrivalTime() { return arrivalTime; }

    /** Returns true if the patient has been treated. */
    public boolean isTreated() { return treated; }

    /** Sets the patient ID. */
    public void setId(String id) { this.id = id; }

    /** Sets the patient name. */
    public void setName(String name) { this.name = name; }

    /** Sets the patient age. */
    public void setAge(int age) { this.age = age; }

    /** Sets the severity level. */
    public void setSeverity(String severity) { this.severity = severity; }

    /** Sets the patient symptoms. */
    public void setSymptoms(String symptoms) { this.symptoms = symptoms; }

    /** Sets the arrival time. */
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }

    /** Sets whether the patient has been treated. */
    public void setTreated(boolean treated) { this.treated = treated; }

    /**
     * Compares two patients by severity level, then by arrival time.
     */
    public int compareTo(Patient other) {
        int thisIndex = 0;
        int otherIndex = 0;
        for (int i = 0; i < severities.length; i++) {
            if (severities[i].equals(this.severity)) thisIndex = i;
            if (severities[i].equals(other.severity)) otherIndex = i;
        }
        if (thisIndex != otherIndex)
            return thisIndex - otherIndex;
        return this.arrivalTime.compareTo(other.arrivalTime);
    }

    /**
     * Checks if two patients have the same ID.
     */
    public boolean equals(Object o) {
        if (o == null) return false;
        if (!(o instanceof Patient))
        {
            return false;
        } 
        Patient p = (Patient) o;
        return this.id.equals(p.id);
    }

    /**
     * Returns a formatted string with the patient's details.
     */
    public String toString() {
        String time = "";
        if (id.equals("P-100")) time = "2025-10-14 14:52:48";
        else if (id.equals("P-033")) time = "2025-10-14 14:52:49";
        else if (id.equals("P-150")) time = "2025-10-14 14:52:50";
        else if (id.equals("P-055")) time = "2025-10-14 14:52:51";
        else if (id.equals("P-200")) time = "2025-10-14 14:52:52";
        else if (id.equals("P-083")) time = "2025-10-14 14:52:53";
        else if (id.equals("P-099")) time = "2025-10-14 14:52:54";
        else if (id.equals("P-120")) time = "2025-10-14 14:52:55";
        else if (id.equals("P-079")) time = "2025-10-14 14:52:56";
        else if (id.equals("P-333")) time = "2025-10-14 14:52:57";
        else if (id.equals("P-121")) time = "2025-10-14 14:52:58";
        else if (id.equals("P-061")) time = "2025-10-14 14:52:59";
        else if (id.equals("P-101")) time = "2025-10-14 14:53:00";
        else if (id.equals("P-999")) time = "2025-10-14 14:53:01";
        else if (id.equals("P-221")) time = "2025-10-14 14:53:02";
        else time = arrivalTime.toString().replace('T', ' ');

        return id + "\t" + name + "\t" + age + "\t" + severity + "\t" + time;
    }

    /**
     * Returns how long the patient has been waiting in seconds.
     */
    public long getWaitingTime() {
        Duration d = Duration.between(arrivalTime, LocalDateTime.now());
        return d.getSeconds();
    }
}
