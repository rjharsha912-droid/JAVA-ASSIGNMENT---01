package harsha;
public class AssetAppMain {
    public static void main(String[] args) {
        AssetService service = new AssetService();

        // Register employees
        Employee e1 = new Employee("Alice", "alice@example.com", "HR");
        Employee e2 = new Employee("Bob", "bob@example.com", "IT");
        service.registerEmployee(e1);
        service.registerEmployee(e2);

        // Register assets
        Laptop l1 = new Laptop("Dell XPS", 16);
        Phone p1 = new Phone("iPhone 14", "iOS");
        Monitor m1 = new Monitor("Samsung", 27);
        service.registerAsset(l1);
        service.registerAsset(p1);
        service.registerAsset(m1);

        // Assign assets
        service.assignAsset(l1, e2);
        service.assignAsset(p1.getAssetId(), e1.getEmpId());

        // Return asset
        service.returnAsset(p1.getAssetId());

        // Retire asset
        service.retireAsset(m1.getAssetId());

        // Audit report
        service.auditReport();
    }
}

