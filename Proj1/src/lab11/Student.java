package lab11;

import java.text.SimpleDateFormat;
import java.util.Date;
public class Student {
    private String name;
    private Date birthday;

    public Student(String name, Date birthday) {
        this.name = name;
        this.birthday = birthday;
    }

    public String toString(String format) {
        SimpleDateFormat sdf = new SimpleDateFormat(format);
        return name + " дата рождения: " + sdf.format(birthday);
    }

    @Override
    public String toString() {
        return toString("dd.mm.yyyy");
    }
}
