// Cudjoe Elliot, 22470939, Question 3
public class HourlyEmployee extends Employee {
    private final double hourlyRate;
    private final double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay() {
        double regular = Math.min(hoursWorked, 160);
        double overtime = Math.max(0, hoursWorked - 160);
        return regular * hourlyRate + overtime * hourlyRate * 1.5;
    }

    public double getHoursWorked() { return hoursWorked; }

    @Override
    public String getRole() { return "Hourly"; }
}
