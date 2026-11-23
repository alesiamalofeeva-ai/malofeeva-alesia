package library;

public class LibraryDesk {
    public static Book prepareBook(String title, String author,
                                   String inventoryNumber, String shelf) {
        Book book = new Book(title, author, inventoryNumber);
        book.moveToShelf(shelf);
        return book;
    }
}