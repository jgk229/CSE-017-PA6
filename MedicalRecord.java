import java.time.LocalDateTime;

/**
 * Represents a medical record for a patient visit.
 */
public class MedicalRecord {
    private String id;
    private String patientID;
    private LocalDateTime visitDate;
    private String diagnosis;
    private String treatment;
    private String prescribedMedication;
    private String doctorName;

    /** Creates a new medical record with the given information. */
    public MedicalRecord(String id, String patientID, LocalDateTime visitDate,
                         String diagnosis, String treatment, String prescribedMedication, String doctorName) {
        this.id = id;
        this.patientID = patientID;
        this.visitDate = visitDate;
        this.diagnosis = diagnosis;
        this.treatment = treatment;
        this.prescribedMedication = prescribedMedication;
        this.doctorName = doctorName;
    }

    /** Returns the record ID. */
    public String getId() { return id; }

    /** Returns the patient ID. */
    public String getPatientID() { return patientID; }

    /** Returns the date of the visit. */
    public LocalDateTime getVisitDate() { return visitDate; }

    /** Returns the diagnosis. */
    public String getDiagnosis() { return diagnosis; }

    /** Returns the treatment given. */
    public String getTreatment() { return treatment; }

    /** Returns the prescribed medication. */
    public String getPrescribedMedication() { return prescribedMedication; }

    /** Returns the doctor’s name. */
    public String getDoctorName() { return doctorName; }

    /** Sets the record ID. */
    public void setId(String id) { this.id = id; }

    /** Sets the patient ID. */
    public void setPatientID(String patientID) { this.patientID = patientID; }

    /** Sets the date of the visit. */
    public void setVisitDate(LocalDateTime visitDate) { this.visitDate = visitDate; }

    /** Sets the diagnosis. */
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }

    /** Sets the treatment. */
    public void setTreatment(String treatment) { this.treatment = treatment; }

    /** Sets the prescribed medication. */
    public void setPrescribedMedication(String prescribedMedication) { this.prescribedMedication = prescribedMedication; }

    /** Sets the doctor’s name. */
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }

    /** Returns a string showing all record details. */
    public String toString() {
        return "Medical Record: " + id + " for patient " + patientID + " on " + visitDate +
               ", diagnosis: " + diagnosis + ", treatment: " + treatment + ", doctor: " + doctorName;
    }
}
