package lab11;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class t4 {

    static <T extends Comparable<T>> void sortList(List<T> list) {
        Collections.sort(list);
    }

    static double calculateSum(List<? extends Number> list) {
        double sum = 0;
        for (Number n : list) {
            sum += n.doubleValue();
        }
        return sum;
    }

    static <T extends Comparable<T>> T findMax(List<T> list) {
        T max = list.getFirst();
        for (T item : list) {
            if (item.compareTo(max) > 0) {
                max = item;
            }
        }
        return max;
    }

    static void printList(List<? extends Number> list) {
        System.out.print("Sorted List: ");
        for (Number n : list) {
            System.out.print(n + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        List<Number> mixedList = new ArrayList<>();
        mixedList.add(15);
        mixedList.add(3.5);
        mixedList.add(7);
        mixedList.add(2.1);
        mixedList.add(20);
        mixedList.add(8.9);
        mixedList.add(1);
        mixedList.add(14.4);

        List<Double> convertedList = new ArrayList<>();
        for (Number n : mixedList) {
            convertedList.add(n.doubleValue());
        }

        sortList(convertedList);
        printList(convertedList);

        double sum = calculateSum(convertedList);
        System.out.println("Sum of all elements: " + sum);

        double max = findMax(convertedList);
        System.out.println("Maximum value: " + max);
    }
}
