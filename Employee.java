/**
 * Represents an employee in the system.
 * Implements encapsulation with private fields and public accessors.
 */
public class Employee {
    private int id;
    private String name;
    private String department;

    /**
     * Constructor to initialize an Employee object.
     *
     * @param id          Unique identifier for the employee
     * @param name        Name of the employee
     * @param department  Department of the employee
     */
    public Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Employee[ID=" + id + ", Name=" + name + ", Department=" + department + "]";
    }
}
