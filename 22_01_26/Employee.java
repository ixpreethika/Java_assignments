public class Employee {

    int id;
    String name;
    double monthlySalary;
    static String companyName = "Maruthi";

    public Employee(int id, String name, double monthlySalary) {
        this.id = id;
        this.name = name;
        this.monthlySalary = monthlySalary;
    }

    double calculateAnnualSalary() {
        return monthlySalary * 12;
    }

    void displayEmployeeDetails() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Company: " + companyName);
        System.out.println("Annual Salary: " + calculateAnnualSalary());
        
    }

    public static void main(String[] args) {
        Employee e1 = new Employee(101, "Preethika", 50000);
        Employee e2 = new Employee(102, "Thadihetty", 60000);

        e1.displayEmployeeDetails();
        e2.displayEmployeeDetails();
    }
}
