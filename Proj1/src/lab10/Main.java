package lab10;

import java.util.*;


public class Main {
    private ArrayList<Student> iDNumber;

    public Main() {
        iDNumber = new ArrayList<>();
    }

    public void setArray() {
        iDNumber.add(new Student("Саша", "Саша", "Промышленная информатика", 1, "К", 3.2));
        iDNumber.add(new Student("Антон", "Антон", "Промышленная информатика", 2, "к", 4.5));
        iDNumber.add(new Student("Андрей", "Андрей", "Промышленная информатика", 1, "к", 3.1));
    }
    public void quicksort() {
        Collections.sort(iDNumber, new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                return Double.compare(s2.getGpa(), s1.getGpa());
            }
        });
    }

    public void mergeSort() {
        if (iDNumber.size() <= 1) return;

        ArrayList<Student> left = new ArrayList<>();
        ArrayList<Student> right = new ArrayList<>();

        int mid = iDNumber.size() / 2;

        for (int i = 0; i < mid; i++) left.add(iDNumber.get(i));
        for (int i = mid; i < iDNumber.size(); i++) right.add(iDNumber.get(i));

        iDNumber = merge(left, right);
    }
    private ArrayList<Student> merge(ArrayList<Student> left, ArrayList<Student> right) {
        ArrayList<Student> result = new ArrayList<>();
        int i = 0, j = 0;

        Comparator<Student> comp = new Comparator<Student>() {
            public int compare(Student s1, Student s2) {
                return Double.compare(s2.getGpa(), s1.getGpa());
            }
        };

        while (i < left.size() && j < right.size()) {
            if (comp.compare(left.get(i), right.get(j)) <= 0) {
                result.add(left.get(i));
                i++;
            } else {
                result.add(right.get(j));
                j++;
            }
        }

        while (i < left.size()) {
            result.add(left.get(i));
            i++;
        }

        while (j < right.size()) {
            result.add(right.get(j));
            j++;
        }

        return result;
    }

    public void outArray() {
        for (Student student : iDNumber) {
            System.out.println(student);
        }
    }

    public void sortByCourse() {
        Collections.sort(iDNumber, new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                return Integer.compare(s1.getCourse(), s2.getCourse());
            }
        });
    }
    public static void main(String[] args) {
        Main sorter = new Main();
        sorter.setArray();
        sorter.outArray();

        System.out.println("\nПосле быстрой сортировки по GPA:");
        sorter.quicksort();
        sorter.outArray();


        System.out.println("\nПосле сортировки по курсу:");
        sorter.sortByCourse();
        sorter.outArray();

        System.out.println("\nПосле сортировки слиянием по GPA");
        sorter.mergeSort();
        sorter.outArray();

    }
}