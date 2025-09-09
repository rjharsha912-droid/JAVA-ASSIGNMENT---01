package harsha;
public class Phone extends Asset {
    private String os;

    public Phone(String model, String os) {
        super("Phone", model);
        this.os = os;
    }

    @Override
    public double depreciation() {
        return 0.30; // 30% yearly
    }

    @Override
    public void display() {
        System.out.println("Phone [" + assetId + "] Model: " + model + ", OS: " + os + ", Status: " + status);
    }
}
