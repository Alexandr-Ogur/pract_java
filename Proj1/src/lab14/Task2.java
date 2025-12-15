package lab14;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Task2 {
    public static void main(String[] args) {
        // Регулярное выражение для точного соответствия строке
        String regex = "^abcdefghijklmnopqrstuv18340$";

        String[] testStrings = {
                "abcdefghijklmnopqrstuv18340",      // правильный
                "abcdefghijklmnoasdfasdpqrstuv18340", // неправильный
                "abcdefghijklmnopqrstuv18340 ",     // неправильный (пробел в конце)
                " abcdefghijklmnopqrstuv18340",     // неправильный (пробел в начале)
                "abcdefghijklmnopqrstuv18341"       // неправильный (цифра изменена)
        };

        Pattern pattern = Pattern.compile(regex);

        for (String test : testStrings) {
            Matcher matcher = pattern.matcher(test);
            boolean matches = matcher.matches();
            System.out.println("\"" + test + "\" -> " + (matches ? "Правильно" : "Неправильно"));
        }
    }
}