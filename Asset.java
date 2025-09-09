package harsha;
import java.util.UUID;

public abstract class Asset {
    protected String assetId;
    protected String type;
    protected String model;
    protected String status;   // IN_STOCK, ASSIGNED, RETIRED
    protected Employee assignedTo;

    public Asset(String type, String model) {
        this.assetId = UUID.randomUUID().toString().substring(0, 8);
        this.type = type;
        this.model = model;
        this.status = "IN_STOCK";
        this.assignedTo = null;
    }

    // Getters and setters
    public String getAssetId() { return assetId; }
    public String getType() { return type; }
    public String getModel() { return model; }
    public String getStatus() { return status; }
    public Employee getAssignedTo() { return assignedTo; }

    public void setStatus(String status) { this.status = status; }
    public void setAssignedTo(Employee emp) { this.assignedTo = emp; }

    // Abstract methods for overriding
    public abstract double depreciation();
    public abstract void display();
}

