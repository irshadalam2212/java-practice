package Module3;

public class EmployeePayroll {
    private double salary;

    EmployeePayroll(double salary) {
        setSalary(salary);
    }

    // getter
    public double getSalary() {
        return this.salary;
    }

    // setter
    public void setSalary(double amount) {

        if (amount <= 0) {
            System.out.println("Amount should be greater than 0.");
            return;
        }

        this.salary = amount;
        System.out.println("Salary updated successfully.");
    }
}
