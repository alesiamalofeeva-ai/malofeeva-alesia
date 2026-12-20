import java.util.Scanner;

public class task1 {
    public static void main(String[] args) {
        String[] directions = {"Казань", "Москва", "Самара"};
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Введите номер направления (1-3): ");
            String line = scanner.nextLine();
            try {
                int number = Integer.parseInt(line.trim());
                String direction = directions[number - 1];
                System.out.println("Направление: " + direction);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: нужно ввести целое число. Повторите ввод.");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Ошибка: номер должен быть от 1 до 3. Повторите ввод.");
            }
        }
    }
}