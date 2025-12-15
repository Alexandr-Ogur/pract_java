package lab13.Task2;

import java.util.StringTokenizer;

class Person {
    private String lastName;
    private String firstName;
    private String middleName;

    public Person(String lastName, String firstName, String middleName) {
        this.lastName = lastName != null ? lastName : "";
        this.firstName = firstName != null ? firstName : "";
        this.middleName = middleName != null ? middleName : "";
    }

    // Функция возвращающая Фамилию И.О.
    public String getFullName() {
        StringBuilder sb = new StringBuilder(lastName);

        if (!firstName.isEmpty()) {
            sb.append(" ").append(firstName.charAt(0)).append(".");
        }
        if (!middleName.isEmpty()) {
            sb.append(middleName.charAt(0)).append(".");
        }

        return sb.toString();
    }

    @Override
    public String toString() {
        return getFullName();
    }
}

