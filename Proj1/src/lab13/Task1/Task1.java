package lab13.Task1;

public class Task1 {
    public static void main(String[] args) {
        doStuff("I like Java!!!");
    }
    public static void doStuff(String str){
        System.out.println(str.charAt(str.length() - 1));// Последний символ строки
        System.out.println(str.endsWith("!!!"));// Заканчивается на "!!!"
        System.out.println(str.startsWith("I like"));// Начинается на "I like"
        System.out.println(str.contains("Java"));// Содержит подстроку "Java"
        System.out.println(str.indexOf("Java"));// Позиция первого вхождения "Java"
        str = str.replace('a', 'o');// Заменяем все 'a' на 'o'
        System.out.println(str);
        str = str.toUpperCase();// Преобразуем к верхнему регистру
        System.out.println(str);
        str = str.toLowerCase();// Преобразуем к нижнему регистру
        System.out.println(str);
        System.out.println(str.substring(7, 11));// Вырезаем подстроку с 7 по 10 символ

    }
}