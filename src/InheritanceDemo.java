import java.util.ArrayList;

public class InheritanceDemo {
    public static void main(String[] args) {
        ArrayList<Worker> workers = new ArrayList<>();

        workers.add(new Worker("Alice", "Brown", "W001", "Ms.", 1990, 20.0));
        workers.add(new Worker("Bob", "Smith", "W002", "Mr.", 1985, 25.0));
        workers.add(new Worker("Charlie", "Johnson", "W003", "Mr.", 1992, 30.0));

        workers.add(new SalaryWorker("Dana", "Miller", "S001", "Dr.", 1975, 0, 52000.0));
        workers.add(new SalaryWorker("Evan", "Davis", "S002", "Prof.", 1980, 0, 78000.0));
        workers.add(new SalaryWorker("Fiona", "Wilson", "S003", "Ms.", 1995, 0, 65000.0));

        double[] weeks = {40, 50, 40};

        for (int i = 0; i < weeks.length; i++) {
            System.out.println("\n--- Week " + (i + 1) + " (" + weeks[i] + " hours) ---");
            for (Worker w : workers) {
                w.displayWeeklyPay(weeks[i]);
            }
        }
    }
}
