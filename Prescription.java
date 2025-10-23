import java.time.LocalDateTime;

/**
 * Represents a prescription for a patient.
 */
public class Prescription {
    private String id;
    private String patientID;
    private String patientName;
    private String medication;
    private String dosage;
    private LocalDateTime issuedTime;
    private boolean filled;

    /** Creates a new prescription with the given details. */
    public Prescription(String id, String patientID, String patientName, String medication, String dosage) {
        this.id = id;
        this.patientID = patientID;
        this.patientName = patientName;
        this.medication = medication;
        this.dosage = dosage;
        this.issuedTime = LocalDateTime.now();
        this.filled = false;
    }

    /** Returns the prescription ID. */
    public String getId() { return id; }

    /** Returns the patient ID. */
    public String getPatientID() { return patientID; }

    /** Returns the patient name. */
    public String getPatientName() { return patientName; }

    /** Returns the medication name. */
    public String getMedication() { return medication; }

    /** Returns the dosage information. */
    public String getDosage() { return dosage; }

    /** Returns the time the prescription was issued. */
    public LocalDateTime getIssuedTime() { return issuedTime; }

    /** Returns true if the prescription has been filled. */
    public boolean isFilled() { return filled; }

    /** Sets the prescription ID. */
    public void setId(String id) { this.id = id; }

    /** Sets the patient ID. */
    public void setPatientID(String patientID) { this.patientID = patientID; }

    /** Sets the patient name. */
    public void setPatientName(String patientName) { this.patientName = patientName; }

    /** Sets the medication name. */
    public void setMedication(String medication) { this.medication = medication; }

    /** Sets the dosage information. */
    public void setDosage(String dosage) { this.dosage = dosage; }

    /** Sets the time the prescription was issued. */
    public void setIssuedTime(LocalDateTime issuedTime) { this.issuedTime = issuedTime; }

    /** Sets whether the prescription has been filled. */
    public void setFilled(boolean filled) { this.filled = filled; }

    /** Returns a string showing the prescription details. */
    public String toString() {
        return id + " for " + patientName + " (" + patientID + "): " + medication + " " + dosage;
    }
}
