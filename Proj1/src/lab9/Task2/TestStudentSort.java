package lab9.Task2;

public class TestStudentSort {

    public static void main(String[] args) {
        QuickSort comparator = new QuickSort();
        Student[] students = {
                new Student(105, "Миша", 3.1),
                new Student(102, "Саша", 4.2),
                new Student(107, "Маша", 3.6),
                new Student(101, "Петя", 5.0)
        };
        comparator.quickSort(students);
        printStudents(students);
    }
    public static void printStudents(Student[] students) {
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }
    }
}
