// Cudjoe Elliot, 22470939, Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "EMP001", 3500),
            new HourlyEmployee("Kofi Asare", "EMP002", 30, 170),
            new CommissionEmployee("Abena Osei", "EMP003", 2000, 5000, 0.08),
            new Intern("Yaw Boateng", "INT001")
        };

        for (Employee employee : staff) System.out.println(employee);
        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("10%% bonus for Ama: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus for Ama: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));
        for (Employee employee : staff) System.out.println(Payroll.describe(employee));
    }
}
