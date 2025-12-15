package lab10;

class Student {
    private String name;
    private String surname;
    private String specialty;
    private int course;
    private String group;
    private double gpa;

    public Student(String name, String surname, String specialty, int course, String group, double gpa) {
        this.name = name;
        this.surname = surname;
        this.specialty = specialty;
        this.course = course;
        this.group = group;
        this.gpa = gpa;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getSpecialty() {
        return specialty;
    }

    public int getCourse() {
        return course;
    }

    public String getGroup() {
        return group;
    }

    public double getGpa() {
        return gpa;
    }

    @Override
    public String toString() {
        return "Имя: " + name + ", Фамилия:  " + surname + ", Специальность: " + specialty + ", Курс: " + course + ", Группа: " + group + ", Ср. балл: " + gpa + ")";
    }
}
