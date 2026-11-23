package app;

import library.Book;
import library.LibraryDesk;
public class Main {
    public static void main(String[] args) {
        Book hobbit1 = new Book("Мартин Иден", "Джек Лондон");
        Book hobbit2 = new Book("Мартин Иден", "Джек Лондон");
        Book treasure = LibraryDesk.prepareBook("Молодая гвардия", "Фадеев", "B-003", "A2");
        Book demo = Book.createDemo();
        hobbit1.printInfo();
        hobbit2.printInfo();
        treasure.printInfo();
        demo.printInfo();
        System.out.println("Создано книг: " + Book.getCreatedCount());
        System.out.println("Выдача 1-го экземпляра: " + hobbit1.borrow());
        System.out.println("Повторная выдача 1-го: " + hobbit1.borrow());
        hobbit1.printInfo();
        hobbit2.printInfo();
        System.out.println("Выдача 2-го экземпляра: " + hobbit2.borrow());
        System.out.println("Возврат 1-го: " + hobbit1.giveBack());
        System.out.println("Повторный возврат 1-го: " + hobbit1.giveBack());
        hobbit1.printInfo();
        hobbit2.printInfo();
        Book sameBook = hobbit1;
        System.out.println("Выдача через sameBook: " + sameBook.borrow());
        System.out.println("Выдача через hobbit1: " + hobbit1.borrow());
        System.out.println("Создано книг: " + Book.getCreatedCount());
    }
}