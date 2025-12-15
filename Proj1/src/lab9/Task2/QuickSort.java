package lab9.Task2;
import java.util.Comparator;

class QuickSort implements Comparator<Student> {

    public static Student[] students1;
    @Override
    public int compare(Student s1, Student s2) {
        return Double.compare(s2.getGpa(), s1.getGpa());
    }
    public void quickSort(Student[] students) {
        students1 = students;
        quickSortRecursive(0, students.length - 1);
    }

    private void quickSortRecursive(int low, int high) {
        if (low < high) {
            int pivotIndex = partition(low, high);
            quickSortRecursive(low, pivotIndex - 1);
            quickSortRecursive(pivotIndex + 1, high);
        }
    }

    private int partition(int low, int high) {
        Student pivot = students1[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (compare(students1[j], pivot) <= 0) {
                i++;
                swap(students1, i, j);
            }
        }

        swap(students1, i + 1, high);
        return i + 1;
    }

    private void swap(Student[] students, int i, int j) {
        Student temp = students[i];
        students[i] = students[j];
        students[j] = temp;
    }
}