package com.trainning.program;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RemoveDupToList {
    public static void main(String[] args) {

        List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> list2 = Arrays.asList(3, 4, 5, 6, 7);

        List<Integer> mergedList = new ArrayList<>();

        // Add elements from first list
        for (int num : list1) {
            if (!mergedList.contains(num)) {
                mergedList.add(num);
            }
        }
        // Add elements from second list
        for (int num : list2) {
            if (!mergedList.contains(num)) {
                mergedList.add(num);
            }
        }
        System.out.println("Merged list without duplicates: " + mergedList);
    }
}
