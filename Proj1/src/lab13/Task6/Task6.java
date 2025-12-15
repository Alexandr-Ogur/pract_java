package lab13.Task6;

import java.io.*;
import java.util.*;

public class Task6 {

    public static void main(String[] args) throws IOException {
        Scanner s = new Scanner(System.in);
        System.out.print("Введите имя файла: ");
        String fileName = s.nextLine();

        List<String> words = words(fileName);
        String result = getLine(words);
        System.out.println("Результат: " + result);
    }

    public static List<String> words(String fileName) throws IOException {
        List<String> words = new ArrayList<>();
        BufferedReader fileReader = new BufferedReader(new FileReader(fileName));
        String line;

        while ((line = fileReader.readLine()) != null) {
            String[] lineWords = line.split(" ");
            for (String word : lineWords) {
                if (!word.isEmpty()) {
                    words.add(word);
                }
            }
        }
        fileReader.close();
        return words;
    }

    public static String getLine(List<String> words) {
        if (words.isEmpty()) return "";

        List<String> result = new ArrayList<>();
        boolean[] used = new boolean[words.size()];

        result.add(words.get(0));
        used[0] = true;

        boolean found = true;
        while (found) {
            found = false;
            for (int i = 0; i < words.size(); i++) {
                if (!used[i]) {
                    String currentWord = words.get(i);
                    String lastResult = result.get(result.size() - 1);

                    if (lastResult.toLowerCase().charAt(lastResult.length() - 1) ==
                            currentWord.toLowerCase().charAt(0)) {
                        result.add(currentWord);
                        used[i] = true;
                        found = true;
                        break;
                    }
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for (String word : result) {
            sb.append(word).append(" ");
        }
        return sb.toString();
    }
}