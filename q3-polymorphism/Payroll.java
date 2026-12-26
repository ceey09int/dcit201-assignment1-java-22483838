// Name: Christian Amponsah
// Student ID: 22483838
// Question: 3 - Polymorphism

public class Payroll {

    public static double calculateTotalPayroll(Employee[] employees) {
        double total = 0;

        for (Employee employee : employees) {
            total += employee.calculatePay();
        }

        return total;
    }

    // 10% bonus
    public static double calculateBonus(Employee employee) {
        return employee.calculatePay() * 0.10;
    }

    // Bonus using a percentage supplied by the user
    public static double calculateBonus(Employee employee, double percent) {
        return employee.calculatePay() * (percent / 100);
    }

    public static void describeEmployee(Employee employee) {

        if (employee instanceof HourlyEmployee hourly) {
            System.out.println(hourly.getName() + " is an hourly employee.");

        } else if (employee instanceof CommissionEmployee commission) {
            System.out.println(commission.getName() + " is a commission employee.");

        } else if (employee instanceof Intern intern) {
            System.out.println(intern.getName() + " is an intern.");

        } else {
            System.out.println(employee.getName() + " is a salaried employee.");
        }
    }
}
