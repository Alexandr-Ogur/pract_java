package lab21;

import java.io.File;

public class Task4 {
    public static void printFirst5DirItems(String path) {
        File dir = new File(path);
        if (dir.exists() && dir.isDirectory()) {
            File[] files = dir.listFiles();
            if (files != null) {
                for (int i = 0; i < Math.min(5, files.length); i++) {
                    System.out.println(files[i].getName());
                }
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("Первые 5 элементов каталога:");
        printFirst5DirItems(".");
    }
}