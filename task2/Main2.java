package task2;
import java.util.Scanner;


public class Main2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Адрес: ");
            String address = scanner.nextLine();
            System.out.print("Вес (кг): ");
            String weightText = scanner.nextLine();

            try {
                int weight = Integer.parseInt(weightText.trim());
                Parcel parcel = new Parcel(address, weight);
                System.out.println("Посылка создана: " + parcel);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: вес должен быть целым числом. Введите данные заново.");
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage() + ". Введите данные заново.");
            }
        }
    }
}