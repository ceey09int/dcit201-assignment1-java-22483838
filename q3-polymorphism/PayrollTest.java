// Name: Christian Amponsah
// Student ID: 22483838
// Question: 3 - Polymorphism

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] employees = {
            new Employee("Kofi", "ST001", 5000),
            new HourlyEmployee("Ama", "ST002", 30, 170),
            new CommissionEmployee("Yaw", "ST003", 3000, 10000, 0.05),
            new Intern("Abena", "ST004")
        };

        System.out.println("===== EMPLOYEE PAYROLL =====");

        for (Employee employee : employees) {
            System.out.println(employee);
        }System.out.println("\n===== BONUS METHOD OVERLOADING =====");

System.out.println("Kofi 10% Bonus: GHS "
        + Payroll.calculateBonus(employees[0]));

System.out.println("Kofi 15% Bonus: GHS "
        + Payroll.calculateBonus(employees[0], 15));

        System.out.println("\n===== TOTAL PAYROLL =====");
        System.out.println("GHS " +
                Payroll.calculateTotalPayroll(employees));


        System.out.println("\n===== EMPLOYEE BONUSES =====");

        for (Employee employee : employees) {
            System.out.println(employee.getName() +
                    " Bonus: GHS " +
                    Payroll.calculateBonus(employee));
        }

        System.out.println("\n===== EMPLOYEE DESCRIPTIONS =====");

        for (Employee employee : employees) {
            Payroll.describeEmployee(employee);
        }
    }
}
