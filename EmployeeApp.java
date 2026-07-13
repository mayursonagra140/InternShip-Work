import java.util.ArrayList;
import java.util.Scanner;

/**
 * The main driver class for the Employee Management System console application.
 * Manages CRUD operations for Employees in a menu-driven program.
 */
public class EmployeeApp {
    private static final ArrayList<Employee> employees = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("     Welcome to Employee Management System        ");
        System.out.println("==================================================");

        while (true) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Update Department");
            System.out.println("5. Exit");

            int choice = readIntInput("Enter your choice (1-5): ");

            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    viewEmployees();
                    break;
                case 3:
                    searchEmployee();
                    break;
                case 4:
                    updateDepartment();
                    break;
                case 5:
                    System.out.println("\nThank you for using Employee Management System. Goodbye!");
                    sc.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please select an option between 1 and 5.");
            }
        }
    }

    /**
     * Option 1: Adds a new employee to the list.
     * Prevents duplicate employee IDs and validates all input fields.
     */
    private static void addEmployee() {
        System.out.println("\n--- Add New Employee ---");
        int id;
        while (true) {
            id = readIntInput("Enter Employee ID (positive integer): ");
            if (id <= 0) {
                System.out.println("Error: ID must be a positive integer.");
                continue;
            }
            if (findEmployeeById(id) != null) {
                System.out.println("Error: An employee with ID " + id + " already exists. Try another ID.");
                continue;
            }
            break;
        }

        String name = readStringInput("Enter Employee Name: ");
        String dept = readStringInput("Enter Department: ");

        employees.add(new Employee(id, name, dept));
        System.out.println("\nSUCCESS: Employee added successfully.");
    }

    /**
     * Option 2: Displays all employees in a clean ASCII table format.
     */
    private static void viewEmployees() {
        if (employees.isEmpty()) {
            System.out.println("\n------------------------------------------------");
            System.out.println("No employees found in the system.");
            System.out.println("------------------------------------------------");
            return;
        }

        System.out.println("\n==================================================");
        System.out.println("                 EMPLOYEE DATABASE                ");
        System.out.println("==================================================");
        System.out.printf("| %-8s | %-20s | %-15s |%n", "ID", "Name", "Department");
        System.out.println("--------------------------------------------------");
        for (Employee e : employees) {
            System.out.printf("| %-8d | %-20s | %-15s |%n", e.getId(), e.getName(), e.getDepartment());
        }
        System.out.println("==================================================");
    }

    /**
     * Option 3: Searches for an employee by ID and prints details if found.
     */
    private static void searchEmployee() {
        System.out.println("\n--- Search Employee ---");
        int id = readIntInput("Enter Employee ID to search: ");
        Employee e = findEmployeeById(id);

        if (e != null) {
            System.out.println("\n--- Employee Details ---");
            System.out.println("ID:         " + e.getId());
            System.out.println("Name:       " + e.getName());
            System.out.println("Department: " + e.getDepartment());
            System.out.println("-------------------------");
        } else {
            System.out.println("\nError: Employee with ID " + id + " not found.");
        }
    }

    /**
     * Option 4: Updates the department of an existing employee.
     */
    private static void updateDepartment() {
        System.out.println("\n--- Update Department ---");
        int id = readIntInput("Enter Employee ID to update: ");
        Employee e = findEmployeeById(id);

        if (e != null) {
            System.out.println("Current details: " + e.getName() + " (" + e.getDepartment() + ")");
            String newDept = readStringInput("Enter New Department: ");
            e.setDepartment(newDept);
            System.out.println("\nSUCCESS: Department updated successfully.");
        } else {
            System.out.println("\nError: Employee with ID " + id + " not found.");
        }
    }

    // Helper method to find an employee by ID
    private static Employee findEmployeeById(int id) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }

    // Helper to read and validate integer inputs from console
    private static int readIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Error: Input cannot be empty. Please enter an integer.");
                continue;
            }
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid number format. Please enter a valid integer.");
            }
        }
    }

    // Helper to read non-empty string inputs from console
    private static String readStringInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Error: Input cannot be empty. Please enter some text.");
                continue;
            }
            return input;
        }
    }
}
