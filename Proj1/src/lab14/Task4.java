package lab14;

import java.util.regex.Pattern;

public class Task4 {
    public static void main(String[] args) {

        var text1 = "(1 + 8) - 9 / 4 ";
        var text2 = "6 / 5 – 2 * 9   ";
        var regex = "\\d\\s\\+";
        var pattern = Pattern.compile(regex);
        var matcher1 = pattern.matcher(text1);
        var matcher2 = pattern.matcher(text2);
        System.out.println(text1 + " " + matcher1.find());
        System.out.println(text2 + " " + matcher2.find());
    }
}
