import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HospitalManager hm = new HospitalManager();

        int choice;

        do {
            System.out.println("\n===== HOSPITAL EMERGENCY QUEUE SYSTEM =====");
            System.out.println("1. Add New Patient");
            System.out.println("2. Display Waiting Patients");
            System.out.println("3. Treat Next Patient");
            System.out.println("4. Search Patient");
            System.out.println("5. Display All Patients");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Patient Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Patient Age: ");
                    int age = sc.nextInt();

                    System.out.println("1. High Priority");
                    System.out.println("2. Medium Priority");
                    System.out.println("3. Low Priority");

                    System.out.print("Enter Priority: ");
                    int priority = sc.nextInt();
                    sc.nextLine();

                    if (age <= 0 || priority < 1 || priority > 3) {
                        System.out.println("Invalid input!");
                    } else {
                        hm.addPatient(id, name, age, priority);
                    }
                    break;

                case 2:
                    hm.displayWaiting();
                    break;

                case 3:
                    hm.treatNextPatient();
                    break;

                case 4:
                    System.out.print("Enter Patient ID: ");
                    int searchId = sc.nextInt();
                    sc.nextLine();

                    hm.searchPatient(searchId);
                    break;

                case 5:
                    hm.displayAllPatients();
                    break;

                case 6:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
