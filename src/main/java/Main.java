import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.util.TreeMap;

public class Main {

    private static Boolean compareTreesEqual(Node<Integer> t1, Node<Integer> t2) {
        if (t1 == null) {
            if (t2 == null) return true;
            System.out.println("T1 has " + t1.getData() + " and T2 null");
            return false;
        }
        if (t2 == null) {
            System.out.println("T1 has " + t1.getData() + " and T2 null");
            return false;
        }
        if (t1.getData().compareTo(t2.getData()) != 0) {
            System.out.println("T1 has " + t1.getData() + " and T2 has " + t2.getData());
        }
        return ((t1.getData().compareTo(t2.getData()) == 0) &&
                compareTreesEqual(t1.getLeft(),t2.getLeft()) &&
                compareTreesEqual(t1.getRight(),t2.getRight()));
    }


    public static void main(String[] args) {
        bstTest(100000, 10);
        bstTest(1000000, 10);
        bstTest(10000000, 10);

        treeMapTest(100000, 10);
        treeMapTest(1000000, 10);
        treeMapTest(10000000, 10);
    }

    public static void bstTest(int size, int count) {
        ArrayList<Long> times = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            times.add(runBSTTest(size));
        }

        Long average = 0L;
        for (int i = 0; i < times.size(); i++) {
            average += times.get(i);
        }
        average = average / times.size();
        System.out.println("BST of size " + size + " took an average of " + average + "ms");
    }

    public static long runBSTTest(int size) {
        BST<Integer> tree = new BST<>();
        Random random = new Random();
        ArrayList<Integer> allValues = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            int number = random.nextInt();
            tree.insert(number);
            allValues.add(number);
        }
        long startTime = System.nanoTime();

        for (int i = 0; i < allValues.size(); i++) {
            Integer number = tree.find(allValues.get(i)).getData();
        }

        long endTime = System.nanoTime();
        long executionTime = (endTime - startTime) / 1000000;
        System.out.println("BST of size " + size + " took " + executionTime + "ms");
        return executionTime;
    }

    public static void treeMapTest(int size, int count) {
        ArrayList<Long> times = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            times.add(runTreeMapTest(size));
        }

        Long average = 0L;
        for (int i = 0; i < times.size(); i++) {
            average += times.get(i);
        }
        average = average / times.size();
        System.out.println("TreeMap of size " + size + " took an average of " + average + "ms");
    }

    public static long runTreeMapTest(int size) {
        TreeMap<Integer, Integer> map = new TreeMap<>();
        Random random = new Random();
        ArrayList<Integer> allValues = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            int number = random.nextInt();
            map.put(number, number);
            allValues.add(number);
        }
        long startTime = System.nanoTime();

        for (int i = 0; i < allValues.size(); i++) {
            Integer number = map.get(allValues.get(i));
        }

        long endTime = System.nanoTime();
        long executionTime = (endTime - startTime) / 1000000;
        System.out.println("TreeMap of size " + size + " took " + executionTime + "ms");
        return executionTime;
    }
}