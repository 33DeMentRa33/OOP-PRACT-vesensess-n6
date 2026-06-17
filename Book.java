public class Book {
    private String title;
    private String author;
    private int year;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }

    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setYear(int year) { this.year = year; }

    public void displayInfo() {
        System.out.println("Книга: " + title + ", автор: " + author + ", год: " + year);
    }

    public static void main(String[] args) {
        Book book1 = new Book("Война и мир", "Лев Толстой", 1869);
        Book book2 = new Book("Преступление и наказание", "Федор Достоевский", 1866);

        book1.displayInfo();
        book2.displayInfo();

        book1.setYear(1870);
        System.out.println("Изменение года:");
        book1.displayInfo();
    }
}