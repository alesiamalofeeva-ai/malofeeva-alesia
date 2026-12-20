package SmartPhone;

public abstract class Phone {
    private final String model;
    private int battery;

    public Phone(String model, int battery) {
        this.model = model;
        this.battery = Math.max(0, Math.min(100, battery));
    }

    public String getModel() {
        return model;
    }

    public int getBattery() {
        return battery;
    }

    public void charge(int amount) {
        if (amount > 0) {
            battery = Math.min(100, battery + amount);
        }
    }

    protected boolean spend(int cost) {
        if (cost > battery) {
            return false;
        }
        battery -= cost;
        return true;
    }

    public void printInfo() {
        System.out.println("Модель: " + model
                + ", особенности: " + describeFeatures()
                + ", заряд: " + battery + "%");
    }

    public abstract String describeFeatures();
}