package library;

public class Book{
    private String title;
    public String author;
    String inventoryNumber;
    protected String shelf;
    private boolean borrowed;
    private static int createdCount = 0;
    Book(String title, String author, String inventoryNumber){
        this.title = title;
        this.author = author;
        this.inventoryNumber = inventoryNumber;
        this.shelf = "Не назначена";
        this.borrowed = false;
        createdCount++;
    }
    public Book(String title, String author){
        this(title, author, "Без номера");
    }
    protected Book(String title){
        this(title, "Неизвестен");
    }
    private Book(){
        this("Демонстрационная книга", "Неизвестен");
    }
    private boolean canBorrow(){
        return !borrowed;
    }
    public boolean borrow(){
        if (canBorrow()){
            borrowed = true;
            return true;
        }
        return false;
    }

    public boolean giveBack(){
        if (borrowed){
            borrowed = false;
            return true;
        }
        return false;
    }

    public String getTitle(){
        return title;
    }

    public void printInfo(){
        System.out.println(title + " | " + author + " | " + inventoryNumber
                + " | полка: " + shelf + " | " + (borrowed ? "Выдана" : "Свободна"));
    }

    void assignInventoryNumber(String number){
        this.inventoryNumber = number;
    }

    protected void moveToShelf(String shelf){
        this.shelf = shelf;
    }

    public static int getCreatedCount(){
        return createdCount;
    }

    public static Book createDemo(){
        return new Book();
    }
}