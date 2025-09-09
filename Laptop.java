package harsha;
public class Laptop extends Asset {
    private int ramSize;

    public Laptop(String model, int ramSize) {
        super("Laptop", model);
        this.ramSize = ramSize;
    }

    @Override
    public double depreciation() {
        return 0.20;  // 20% yearly
    }

    @Override
    public void display() {
        System.out.println("Laptop [" + assetId + "] Model: " + model + ", RAM: " + ramSize + "GB, Status: " + status);
    }
}

