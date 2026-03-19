package Iteratorr;

import java.util.ArrayList;
import java.util.Iterator;

public class IteratorveListIterator {

    public static void main(String[] args) {
        ArrayList<Integer> sayilar1 = new ArrayList<>();
        sayilar1.add(1);
        sayilar1.add(2);
        sayilar1.add(3);
        sayilar1.add(4);

        ArrayList<Integer> sayilar2 = new ArrayList<>();
        sayilar2.add(2);
        sayilar2.add(3);
        sayilar2.add(6);
        sayilar2.add(8);
        sayilar2.add(10);

        Iterator<Integer> iterator = sayilar1.iterator();
        while(iterator.hasNext())
        {
            if (sayilar2.contains(iterator.next()))
            {
                iterator.remove();
            }
        }
        System.out.println(sayilar1);
    }
}
