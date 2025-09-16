public class Worker extends Person {
    private double hourlyPayRate;

    public Worker(String firstName, String lastName, String ID, String title, int YOB, double hourlyPayRate) {
        super(firstName, lastName, ID, title, YOB);
        this.hourlyPayRate = hourlyPayRate;
    }

    public double calculateWeeklyPay(double hoursWorked) {
        if (hoursWorked <= 40) {
            return hoursWorked * hourlyPayRate;
        } else {
            double overtimeHours = hoursWorked - 40;
            return (40 * hourlyPayRate) + (overtimeHours * hourlyPayRate * 1.5);
        }
    }

    public void displayWeeklyPay(double hoursWorked) {
        if (hoursWorked <= 40) {
            System.out.printf("%s %s worked %.2f hours. Weekly Pay: $%.2f%n",
                    getTitle(), getLastName(), hoursWorked, calculateWeeklyPay(hoursWorked));
        } else {
            double overtimeHours = hoursWorked - 40;
            double regularPay = 40 * hourlyPayRate;
            double overtimePay = overtimeHours * hourlyPayRate * 1.5;
            System.out.printf("%s %s worked 40 hours ($%.2f) + %.2f OT hours ($%.2f). Total: $%.2f%n",
                    getTitle(), getLastName(), regularPay, overtimeHours, overtimePay, regularPay + overtimePay);
        }
    }

    @Override
    public String toCSV() {
        return super.toCSV() + "," + hourlyPayRate;
    }

    @Override
    public String toXML() {
        return "<Worker>" + super.toXML() + "<HourlyPayRate>" + hourlyPayRate + "</HourlyPayRate></Worker>";
    }

    @Override
    public String toJSON() {
        return "{ \"Worker\": { " + super.toJSON() + ", \"HourlyPayRate\": " + hourlyPayRate + " } }";
    }
}
