import static java.lang.System.out;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Company company = new Company("Peak-soft",10);

    Programer p1 = new Programer(
            "Aziz",
            30,
            95000,
            "Java"
    );

    Programer p2 = new Programer(
            "Jodar",
            24,
            95000,
            "Java"

    );

    Manager m1 = new Manager(
            "Шарипа",
            18,
            100000,
            21
    );
    company.addEmployee(p1);
    company.addEmployee(p2);
    company.addEmployee(m1);

    out.println("all employees");
    company.printAllEmployees();

    out.println("Salary koboitu: ");
    p1.salary(100000);
    p1.info();

    out.println("Sum salary: ");
    out.println(company.calculateTotalSalary());



}
