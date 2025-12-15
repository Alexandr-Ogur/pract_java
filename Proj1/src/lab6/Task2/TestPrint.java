package lab6.Task2;

public class TestPrint {
    public static void main(String[] ags){
        Book book1 = new Book("Война и мир", "Лев Толстой", 1869);
        Book book2 = new Book("Преступление и наказание", "Фёдор Достоевский", 1866);

        Printable[] printables = new Printable[]{book1, book2};
        for (var printable : printables){
            printable.print();
        }
    }
}
