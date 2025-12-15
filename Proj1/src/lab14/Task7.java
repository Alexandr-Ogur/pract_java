package lab14;

import java.util.regex.*;

public class Task7 {
    public static void main(String[] args) {
        Pattern p = Pattern.compile("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)[A-Za-z\\d_]{8,}$");
        String[] passwords = {"F032_Password", "TrySpy1", "smart_pass", "A007"};

        for (String pass : passwords) {
            System.out.println(pass + " -> " + (p.matcher(pass).matches() ? "Надежный" : "Ненадежный"));
        }
    }
}