package lab9.Task1;

public class TestStudentSort {

    public static void insertionSort(Comparable<Student>[] array) {
        for (int i = 1; i < array.length; i++) {
            Comparable<Student> current = array[i];
            int j = i - 1;

            // Сдвигаем элементы, пока не найдем правильную позицию для текущего элемента
            while (j >= 0 && array[j].compareTo((Student) current) > 0) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = current;
        }
    }

    public static void main(String[] args) {
        Student[] students = {
                new Student(5, "Иван"),
                new Student(2, "Мария"),
                new Student(8, "Петр"),
                new Student(1, "Анна"),
                new Student(3, "Сергей")
        };

        System.out.println("Исходный массив студентов:");
        for (Student student : students) {
            System.out.println(student);
        }

        insertionSort(students);

        System.out.println("Отсортированный массив:");
        for (Student student : students) {
            System.out.println(student);
        }
    }
}
