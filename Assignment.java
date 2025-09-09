package harsha;
import java.time.LocalDate;
import java.util.UUID;

public class Assignment {
    private String assignmentId;
    private Asset asset;
    private Employee employee;
    private LocalDate startDate;
    private LocalDate endDate;
    private String condition;

    public Assignment(Asset asset, Employee employee, LocalDate startDate, String condition) {
        this.assignmentId = UUID.randomUUID().toString().substring(0, 6);
        this.asset = asset;
        this.employee = employee;
        this.startDate = startDate;
        this.condition = condition;
    }

    // Getters
    public String getAssignmentId() { return assignmentId; }
    public Asset getAsset() { return asset; }
    public Employee getEmployee() { return employee; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public String getCondition() { return condition; }

    public void closeAssignment(LocalDate endDate, String condition) {
        this.endDate = endDate;
        this.condition = condition;
    }

    public void display() {
        System.out.println("Assignment [" + assignmentId + "] Asset: " + asset.getModel() +
                " → Employee: " + employee.getName() +
                " (From: " + startDate + " To: " + (endDate == null ? "Ongoing" : endDate) + ")");
    }
}
