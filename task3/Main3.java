package task3;

public class Main3 {
    public static void main(String[] args) {
        BookingDesk desk = new BookingDesk(5);
        int[] requests = {2, 10, -1, 3};

        for (int count : requests) {
            System.out.println("Запрос на " + count + " мест");
            try {
                desk.reserve(count);
                System.out.println("Бронь успешна");
            } catch (IllegalArgumentException e) {
                System.out.println("Неверный запрос: " + e.getMessage());
            } catch (NotEnoughSeatsException e) {
                System.out.println("Отказ: " + e.getMessage());
            } finally {
                System.out.println("Запрос обработан");
                System.out.println("Осталось мест: " + desk.getFreeSeats());
            }
            System.out.println();
        }
    }
}