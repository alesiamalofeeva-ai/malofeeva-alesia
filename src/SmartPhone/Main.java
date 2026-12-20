package SmartPhone;

public class Main {

    static int makeCalls(Call[] devices) {
        int success = 0;
        for (Call device : devices) {
            if (device.makeCall()) {
                success++;
            }
        }
        return success;
    }

    static int takePhotos(Photo[] devices) {
        int success = 0;
        for (Photo device : devices) {
            if (device.takePhoto()) {
                success++;
            }
        }
        return success;
    }

    public static void main(String[] args) {
        BasicPhone basic = new BasicPhone("Basic X", 35);
        EcoPhone eco = new EcoPhone("Eco Z", 20);

        System.out.println("=== Начальное состояние ===");
        basic.printInfo();
        eco.printInfo();

        System.out.println("\n=== Один объект через разные ссылки ===");
        Phone phone = basic;
        Call caller = basic;
        Photo camera = basic;
        System.out.println("Звонок: " + caller.makeCall());
        System.out.println("Фото: " + camera.takePhoto());
        System.out.println("Заряд через Phone: " + phone.getBattery() + "%");

        Call[] callers = {basic, eco};
        Photo[] cameras = {basic, eco};

        System.out.println("\n=== Общая обработка ===");
        System.out.println("Успешных звонков: " + makeCalls(callers));
        System.out.println("Успешных фото: " + takePhotos(cameras));
        System.out.println("Заряд Basic: " + basic.getBattery() + "%, Eco: " + eco.getBattery() + "%");

        System.out.println("\n=== Разряжаем звонками ===");
        drainCalls(callers, basic, eco);
        System.out.println("\n=== Разряжаем фотографиями ===");
        drainPhotos(cameras, basic, eco);

        System.out.println("\n=== Зарядка ===");
        basic.charge(50);
        eco.charge(30);
        System.out.println("Заряд Basic: " + basic.getBattery() + "%, Eco: " + eco.getBattery() + "%");
        System.out.println("Успешных звонков: " + makeCalls(callers));
        System.out.println("Успешных фото: " + takePhotos(cameras));
        System.out.println("Заряд Basic: " + basic.getBattery() + "%, Eco: " + eco.getBattery() + "%");

        System.out.println("\n=== Зарядка выше 100 ===");
        basic.charge(500);
        eco.charge(500);
        System.out.println("Заряд Basic: " + basic.getBattery() + "%, Eco: " + eco.getBattery() + "%");
    }

    private static void drainCalls(Call[] devices, Phone a, Phone b) {
        int round = 1;
        int success;
        do {
            success = makeCalls(devices);
            System.out.println("Раунд " + round++ + ": успешных звонков " + success
                    + ", заряд " + a.getBattery() + "% / " + b.getBattery() + "%");
        } while (success > 0);
    }

    private static void drainPhotos(Photo[] devices, Phone a, Phone b) {
        int round = 1;
        int success;
        do {
            success = takePhotos(devices);
            System.out.println("Раунд " + round++ + ": успешных фото " + success
                    + ", заряд " + a.getBattery() + "% / " + b.getBattery() + "%");
        } while (success > 0);
    }
}