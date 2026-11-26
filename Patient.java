public class Patient {

    int id;
    String name;
    int age;
    int priority;
    int arrivalOrder;
    String status;

    public Patient(int id, String name, int age,
                   int priority, int arrivalOrder) {

        this.id = id;
        this.name = name;
        this.age = age;
        this.priority = priority;
        this.arrivalOrder = arrivalOrder;
        this.status = "Waiting";
    }

    public void display() {
        System.out.println(
            id + "  " + name + "  " + age +
            "  " + priority + "  " + status
        );
    }
}