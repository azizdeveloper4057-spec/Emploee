public class Company {
    private String companyName;
    private Employee[] employees;
    private int count;

    public Company(String companyName, int size) {
        this.companyName = companyName;
        employees = new Employee[size];
    }

    public void addEmployee(Employee employee) {
        if (count < employees.length) {
            employees[count++] = employee;
        }
    }

    public void printAllEmployees() {
        for (int i = 0; i < count; i++) {
            employees[i].info();
            System.out.println("----------------");
        }
    }

    public double calculateTotalSalary() {
        double total = 0;

        for (int i = 0; i < count; i++) {
            total += employees[i].getSalary();
        }

        return total;
    }
}
