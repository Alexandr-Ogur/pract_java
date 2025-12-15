package lab9.Task2;
class Student implements Comparable<Student> {
    public String name;
    public double gpa;
    public int id;

    public Student(int id, String name, double gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    public double getGpa() {
        return gpa;
    }
    @Override
    public int compareTo(Student other) {
        return Double.compare(this.gpa, other.gpa); // сравнивается текущий с другим
    }

    @Override
    public String toString() {
        return "id = " + id + ", name = " + name + ", gpa = " + gpa;
    }


}
