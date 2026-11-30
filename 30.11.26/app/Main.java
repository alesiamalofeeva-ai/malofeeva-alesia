package app;

import animals.Animal;
import animals.Cat;
import animals.Dog;

public class Main {
    public static void main(String[] args) {
        Animal[] animals = {
                new Animal("Зверёк", 35),
                new Dog("Шарик", 70),
                new Cat("Мурка")
        };

        for (Animal a : animals) {
            a.printInfo();
            a.makeSound();

            int games = 0;
            while (a.play()) {
                games++;
            }

            a.feed(25);
            a.rest();

            System.out.println("Количество игр: " + games);
            a.printInfo();
            System.out.println();
        }
        Animal fed = new Animal("Тест1", 90);
        fed.feed(50);
        System.out.println("5.1 Энергия после feed(50): " + fed.getEnergy());

        Animal same = new Animal("Тест2", 40);
        same.feed(-5);
        same.feed(0);
        System.out.println("5.2 Энергия после feed(-5) и feed(0): " + same.getEnergy());

        Dog dog = new Dog("Бобик", 20);
        boolean first = dog.play();
        System.out.println("5.3 Первая игра: " + first + ", энергия: " + dog.getEnergy());
        boolean second = dog.play();
        System.out.println("5.3 Вторая игра: " + second + ", энергия: " + dog.getEnergy());

        Dog dog1 = new Dog("Рекс", 60);
        Dog dog2 = new Dog("Тузик", 60);
        dog1.feed(30);
        System.out.println("5.4 Рекс: " + dog1.getEnergy() + ", Тузик: " + dog2.getEnergy());
    }
}