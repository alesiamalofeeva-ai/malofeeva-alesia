package SmartPhone;

public class EcoPhone extends Phone implements Call, Photo {
    private static final int CALL_COST = 5;
    private static final int PHOTO_COST = 4;

    public EcoPhone(String model, int battery) {
        super(model, battery);
    }

    @Override
    public String describeFeatures() {
        return "экономичная модель, звонок -" + CALL_COST + "%, фото -" + PHOTO_COST + "%";
    }

    @Override
    public boolean makeCall() {
        return spend(CALL_COST);
    }

    @Override
    public boolean takePhoto() {
        return spend(PHOTO_COST);
    }
}
