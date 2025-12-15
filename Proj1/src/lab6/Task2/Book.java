package lab6.Task2;

class Book implements Printable {
    private String title;
    private String author;
    private int year;

    // Конструктор
    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    @Override
    public void print() {
        System.out.println("Книга: "+  title + "Автор: " + author + " год издания: " + year);
    }
}