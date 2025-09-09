package harsha;
import java.time.LocalDate;
import java.util.*;

public class AssetService {
    private List<Asset> assets = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();
    private List<Assignment> assignments = new ArrayList<>();

    // Register asset
    public void registerAsset(Asset asset) {
        assets.add(asset);
        System.out.println("Registered Asset: " + asset.getModel());
    }

    // Register employee
    public void registerEmployee(Employee emp) {
        employees.add(emp);
        System.out.println("Registered Employee: " + emp.getName());
    }

    // Method Overloading (assignAsset)
    public void assignAsset(String assetId, String empId) {
        Asset asset = findAsset(assetId);
        Employee emp = findEmployee(empId);
        if (asset != null && emp != null && asset.getStatus().equals("IN_STOCK")) {
            asset.setAssignedTo(emp);
            asset.setStatus("ASSIGNED");
            Assignment asg = new Assignment(asset, emp, LocalDate.now(), "Good");
            assignments.add(asg);
            System.out.println("Assigned " + asset.getModel() + " to " + emp.getName());
        }
    }

    public void assignAsset(Asset asset, Employee emp) {
        assignAsset(asset.getAssetId(), emp.getEmpId());
    }

    public void assignAsset(Asset asset, Employee emp, LocalDate endDate) {
        assignAsset(asset, emp);
        // Optional endDate handling
    }

    // Return asset
    public void returnAsset(String assetId) {
        Asset asset = findAsset(assetId);
        if (asset != null && asset.getStatus().equals("ASSIGNED")) {
            asset.setAssignedTo(null);
            asset.setStatus("IN_STOCK");
            for (Assignment asg : assignments) {
                if (asg.getAsset().equals(asset) && asg.getEndDate() == null) {
                    asg.closeAssignment(LocalDate.now(), "Returned in good condition");
                }
            }
            System.out.println("Returned Asset: " + asset.getModel());
        }
    }

    // Retire asset
    public void retireAsset(String assetId) {
        Asset asset = findAsset(assetId);
        if (asset != null) {
            asset.setStatus("RETIRED");
            System.out.println("Retired Asset: " + asset.getModel());
        }
    }

    // Audit report
    public void auditReport() {
        System.out.println("\n--- Audit Report ---");
        for (Asset asset : assets) {
            asset.display();
        }
        System.out.println("\n--- Department-wise Asset Count ---");
        Map<String, Integer> deptCount = new HashMap<>();
        for (Asset asset : assets) {
            if (asset.getAssignedTo() != null) {
                String dept = asset.getAssignedTo().getDepartment();
                deptCount.put(dept, deptCount.getOrDefault(dept, 0) + 1);
            }
        }
        deptCount.forEach((dept, count) -> System.out.println(dept + ": " + count));
    }

    // Helpers
    private Asset findAsset(String id) {
        return assets.stream().filter(a -> a.getAssetId().equals(id)).findFirst().orElse(null);
    }

    private Employee findEmployee(String id) {
        return employees.stream().filter(e -> e.getEmpId().equals(id)).findFirst().orElse(null);
    }
}
