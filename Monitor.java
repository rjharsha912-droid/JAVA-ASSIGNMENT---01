package harsha;
public class Monitor extends Asset {
    private int screenSize;

    public Monitor(String model, int screenSize) {
        super("Monitor", model);
        this.screenSize = screenSize;
    }

    @Override
    public double depreciation() {
        return 0.10; // 10% yearly
    }

    @Override
    public void display() {
        System.out.println("Monitor [" + assetId + "] Model: " + model + ", Size: " + screenSize + "inch, Status: " + status);
    }
}

