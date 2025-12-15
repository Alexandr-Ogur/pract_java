package lab14;

import java.util.regex.*;

public class Task3 {
    public static void main(String[] args) {
        Pattern p = Pattern.compile("(\\d+(?:\\.\\d+)?)\\s+(USD|RUB|EU)");
        String text = "25.98 USD, 1000 RUB, 45.50 EU, 44 ERR, 0.004 EU";
        Matcher m = p.matcher(text);

        while (m.find()) {
            System.out.println(m.group(1) + " " + m.group(2));
        }
    }
}