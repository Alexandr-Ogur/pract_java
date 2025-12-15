package lab11;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Task5 {
    public static void main(String[] args) {
        var arrList = new ArrayList<Integer>();
        var arrListMillisStart = System.currentTimeMillis();
        for (int i = 0; i < 1_000_000; i++) {
            arrList.add(i);
        }
        arrList.sort((s1, s2) -> Integer.compare(s2, s1));
        var arrListMillisEnd = System.currentTimeMillis();
        System.out.println("arrList дольше на " + (arrListMillisEnd - arrListMillisStart));


        var linkedList = new LinkedList<Integer>();
        var linkedListMillisStart = System.currentTimeMillis();
        for (int i = 0; i < 1_000_000; i++) {
            linkedList.add(i);
        }
        linkedList.sort((s1, s2) -> Integer.compare(s2, s1));
        var linkedListMillisEnd = System.currentTimeMillis();
        System.out.println("linkedList дольше на " + (linkedListMillisEnd - linkedListMillisStart));
    }
}
