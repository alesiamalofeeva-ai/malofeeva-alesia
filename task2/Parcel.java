package task2;
public record Parcel(String address, int weight) {
    public Parcel {
        address = address.strip();
        if (address.isEmpty()) {
            throw new IllegalArgumentException("Адрес не может быть пустым");
        }
        if (weight < 1 || weight > 20) {
            throw new IllegalArgumentException("Вес должен быть от 1 до 20 кг, получено: " + weight);
        }
    }
}