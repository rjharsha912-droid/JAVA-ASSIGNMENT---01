package harsha;
import java.util.UUID;

public class Employee {
    private String empId;
    private String name;
    private String email;
    private String department;

    public Employee(String name, String email, String department) {
        this.empId = UUID.randomUUID().toString().substring(0, 6);
        this.name = name;
        this.email = email;
        this.department = department;
    }

    // Getters
    public String getEmpId() { return empId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getDepartment() { return department; }

    public void display() {
        System.out.println("Employee [" + empId + "] " + name + " (" + department + ")");
    }
}
