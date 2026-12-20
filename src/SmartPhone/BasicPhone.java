package SmartPhone;

public class BasicPhone extends Phone implements Call, Photo {
    private static final int CALL_COST = 10;
    private static final int PHOTO_COST = 8;

    public BasicPhone(String model, int battery) {
        super(model, battery);
    }

    @Override
    public String describeFeatures() {
        return "обычная модель, звонок -" + CALL_COST + "%, фото -" + PHOTO_COST + "%";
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
