package Module1;

public class Employee {
    public static void main(String[] args) {
        EmployeeDetails d = new EmployeeDetails(1, "John Doe", 50000.00);
        d.displayDetails();
        System.out.println("Annual Salary: " + d.annualSalary());
        d.incrementSalary(25);
        d.displayDetails();
    }
}

class EmployeeDetails {
    private int employeeId;
    private String name;
    private double salary;

    private static final int MONTHS_IN_YEAR = 12;

    EmployeeDetails(int employeeId, String name, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
    }

    public void incrementSalary(int percentage) {
        if (percentage <= 0) {
            System.out.println("Invalid percentage.");
            return;
        }
        this.salary += (this.salary * percentage) / 100;
        System.out.println("Salary incremented successfully.");
    }

    public double annualSalary() {
        return this.salary * MONTHS_IN_YEAR;
    }

    public void displayDetails() {
        System.out.println("Id: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}