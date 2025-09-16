public class SalaryWorker extends Worker {
    private double annualSalary;

    public SalaryWorker(String firstName, String lastName, String ID, String title, int YOB,
                        double hourlyPayRate, double annualSalary) {
        super(firstName, lastName, ID, title, YOB, hourlyPayRate);
        this.annualSalary = annualSalary;
    }

    @Override
    public double calculateWeeklyPay(double hoursWorked) {
        return annualSalary / 52.0;  // hoursWorked ignored
    }

    @Override
    public void displayWeeklyPay(double hoursWorked) {
        System.out.printf("%s %s has a salary of $%.2f per year. Weekly Pay: $%.2f%n",
                getTitle(), getLastName(), annualSalary, calculateWeeklyPay(hoursWorked));
    }

    @Override
    public String toCSV() {
        return super.toCSV() + "," + annualSalary;
    }

    @Override
    public String toXML() {
        return "<SalaryWorker>" + super.toXML() + "<AnnualSalary>" + annualSalary + "</AnnualSalary></SalaryWorker>";
    }

    @Override
    public String toJSON() {
        return "{ \"SalaryWorker\": { " + super.toJSON() + ", \"AnnualSalary\": " + annualSalary + " } }";
    }
}
