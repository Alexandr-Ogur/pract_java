package lab2.Task1;

public class TestAuthor {
    public static void main(String[] args) {
        Author author = new Author("Александр", "ogur@mail.ru", 'M');

        // получение имен обоих авторов строчка за строчкой
        System.out.println("Имя авторa: " + author.getName());

        System.out.println("Email автора: " + author.getEmail());

        author.setEmail("sasha@gmail.com");
        System.out.println("Новый email - " + author.getEmail());

        System.out.println("Пол: " + author.getGender());

        System.out.println(author.toString());

    }
}
