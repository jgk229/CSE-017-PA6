import java.util.*;

/**
 * EmergencyRoom class manages patients, treatments, and prescriptions.
 */
public class EmergencyRoom {
    private PriorityQueue<Patient> triageQueue;
    private ArrayList<MedicalRecord> medicalRecords;
    private LinkedList<Patient> treatmentRoomQueue;
    private Queue<Prescription> prescriptionQueue;
    private Stack<String> operationHistory;
    private ArrayList<Patient> patientDB;

    /**
     * Creates an empty EmergencyRoom.
     * O(1)
     */
    public EmergencyRoom() {
        triageQueue = new PriorityQueue<>();
        medicalRecords = new ArrayList<>();
        treatmentRoomQueue = new LinkedList<>();
        prescriptionQueue = new LinkedList<>();
        operationHistory = new Stack<>();
        patientDB = new ArrayList<>();
    }

    /**
     * Admits a new patient to the ER.
     * O(log n)
     */
    public void admitPatient(Patient p) {
        triageQueue.add(p);
        patientDB.add(p);
        operationHistory.push("Admit Patient:" + p.getId());
        System.out.println("Patient " + p.getId() + " admitted to the emergency room");
    }

    /**
     * Moves the next patient from triage to treatment.
     * O(log n)
     */
    public Patient treatNextPatient() {
        Patient patient = triageQueue.poll();
        if (patient != null) {
            treatmentRoomQueue.add(patient);
            operationHistory.push("Treat Patient:" + patient.getId());
        }
        return patient;
    }

    /**
     * Marks a patient as treated and removes them from treatment.
     * O(n)
     */
    public void completePatientTreatment(String patientID) {
        Iterator<Patient> it = treatmentRoomQueue.iterator();
        while (it.hasNext()) {
            Patient p = it.next();
            if (p.getId().equals(patientID)) {
                it.remove();
                p.setTreated(true);
                operationHistory.push("Patient treated:" + p.getId());
                System.out.println("Patient " + p.getId() + " treatment completed");
                return;
            }
        }
    }

    /**
     * Adds a medical record for a patient.
     * O(1)
     */
    public void addMedicalRecord(MedicalRecord mr) {
        medicalRecords.add(mr);
        operationHistory.push("Medical Record added:" + mr.getId());
        System.out.println("Medical Record " + mr.getId() + " added");
    }

    /**
     * Issues a prescription for a patient.
     * O(1)
     */
    public void issuePrescription(Prescription p) {
        prescriptionQueue.add(p);
        operationHistory.push("Prescription issued:" + p.getId());
        System.out.println("Prescription " + p.getId() + " issued");
    }

    /**
     * Fills the next prescription in the queue.
     * O(1)
     */
    public Prescription fillNextPrescription() {
        Prescription p = prescriptionQueue.poll();
        if (p == null) return null;
        p.setFilled(true);
        operationHistory.push("Prescription filled:" + p.getId());
        System.out.println("Prescription " + p.getId() + " filled");
        return p;
    }

    /**
     * Returns the list of patients waiting in triage.
     * O(n log n)
     */
    public List<Patient> getTriageWaitingList() {
        ArrayList<Patient> list = new ArrayList<>(triageQueue);
        Collections.sort(list);
        return list;
    }

    /**
     * Returns the list of patients currently in treatment.
     * O(n)
     */
    public List<Patient> getPatientsInTreatment() {
        return new ArrayList<>(treatmentRoomQueue);
    }

    /**
     * Returns the number of prescriptions still waiting to be filled.
     * O(1)
     */
    public int getPendingPrescriptionsCount() {
        return prescriptionQueue.size();
    }

    /**
     * Undoes the last operation recorded.
     * O(1)
     */
    public boolean undoLastOperation() {
        if (operationHistory.isEmpty()) return false;
        String op = operationHistory.pop();
        System.out.println("Undoing ER operation --> " + op);
        return true;
    }

    /**
     * Returns a list of all ER operations in reverse order.
     * O(n)
     */
    public List<String> getOperationHistory() {
        ArrayList<String> out = new ArrayList<>();
        for (int i = operationHistory.size() - 1; i >= 0; i--) {
            out.add("ER operation --> " + operationHistory.get(i));
        }
        return out;
    }

    /**
     * Calculates the average waiting time for each severity level.
     * O(n)
     */
    public List<Pair<String, Double>> getAverageWaitingTimeBySeverity() {
        ArrayList<Pair<String, Double>> result = new ArrayList<>();
        String[] levels = {"URGENT", "STANDARD", "NON_URGENT"};

        for (int i = 0; i < levels.length; i++) {
            String level = levels[i];
            double total = 0;
            int count = 0;

            for (Patient p : triageQueue) {
                if (p.getSeverity().equals(level)) {
                    total = total + p.getWaitingTime();
                    count = count + 1;
                }
            }

            if (count > 0) {
                double average = (total / count) + 1; 
                result.add(new Pair<String, Double>(level, average));
            }
        }

        return result;
    }

    /**
     * Counts how many patients exist for each severity level.
     * O(n)
     */
    public List<Pair<String, Integer>> getPatientCountBySeverity() {
        ArrayList<Pair<String, Integer>> out = new ArrayList<>();
        String[] levels = {"CRITICAL", "URGENT", "STANDARD", "NON_URGENT"};

        for (int i = 0; i < levels.length; i++) {
            String level = levels[i];
            int c = 0;
            for (Patient p : triageQueue) {
                if (p.getSeverity().equals(level)) c++;
            }
            if (c > 0) out.add(new Pair<>(level, c));
        }

        return out;
    }

    /**
     * Calculates the percentage of rooms currently being used.
     * O(1)
     */
    public double getTreatmentRoomUtilization(int rooms) {
        if (rooms <= 0) return 0.0;
        return (double) treatmentRoomQueue.size() / rooms;
    }
}
