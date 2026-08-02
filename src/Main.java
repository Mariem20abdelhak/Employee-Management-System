public class Main {

    public static void main(String[] args) {

        EmployeeManager manager = new EmployeeManager();

        manager.addEmployee(new Employee(101,"Alice",25, 5000));
        manager.addEmployee(new Employee( 102, "Bob",30,6000));

        System.out.println("Employees:");
        manager.viewEmployees();

        System.out.println("\nUpdating Employee...");
        manager.updateEmployee(101, "Alice Smith",26, 5500);

        manager.viewEmployees();

        System.out.println("\nDeleting Employee...");
        manager.deleteEmployee(102);

        manager.viewEmployees();
    }
}