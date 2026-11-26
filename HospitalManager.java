import java.util.*;

public class HospitalManager {

    LinkedList<Patient> allPatients = new LinkedList<>();

    PriorityQueue<Patient> waitingQueue =
        new PriorityQueue<>(
            Comparator.comparingInt((Patient p) -> p.priority)
                      .thenComparingInt(p -> p.arrivalOrder)
        );

    int arrivalCounter = 0;

    public void addPatient(int id, String name,
                           int age, int priority) {

        for (Patient p : allPatients) {
            if (p.id == id) {
                System.out.println("Patient ID already exists!");
                return;
            }
        }

        Patient p = new Patient(
            id, name, age, priority, ++arrivalCounter
        );

        allPatients.add(p);
        waitingQueue.add(p);

        System.out.println("Patient added successfully!");
    }

    public void displayWaiting() {

        if (waitingQueue.isEmpty()) {
            System.out.println("No patients waiting.");
            return;
        }

        PriorityQueue<Patient> temp =
            new PriorityQueue<>(waitingQueue);

        System.out.println("\n--- Waiting Patients ---");

        while (!temp.isEmpty()) {
            Patient p = temp.poll();
            p.display();
        }
    }

    public void treatNextPatient() {

        Patient p = waitingQueue.poll();

        if (p == null) {
            System.out.println("No patients available.");
            return;
        }

        p.status = "Treated";

        System.out.println("Now attending patient:");
        p.display();
    }

    public void searchPatient(int id) {

        for (Patient p : allPatients) {

            if (p.id == id) {
                System.out.println("Patient Found:");
                p.display();
                return;
            }
        }

        System.out.println("Patient not found.");
    }

    public void displayAllPatients() {

        System.out.println("\n--- All Patient Records ---");

        for (Patient p : allPatients) {
            p.display();
        }
    }
}