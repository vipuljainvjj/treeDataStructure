package com.vipul.tree.heap;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HeapOperation {

    // Min Heap
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(null);

        Scanner scanner = new Scanner(System.in);
        int numberOfQuery = scanner.nextInt();

        for (int i = 0; i < numberOfQuery; i ++) {
            int queryType = scanner.nextInt();

            if (queryType == 1) {
                int element = scanner.nextInt();
                insert(list, element); // Inserting into the heap
            } else if (queryType == 2) {
                int element = scanner.nextInt();
                delete(list, element); // Deleting from the heap
            } else if (queryType == 3) {
                System.out.println(print(list)); // get minimum
            }
        }
        System.out.println(list);
    }

    /**
     * @param list
     * @param element
     * To add element to the heap, we have to insert element at the end of array.
     * then compare element with it parent(k/2),
     * For Min Heap: if element is smaller than it parent then swap the element with the parent.
     */
    static void insert(List<Integer> list, Integer element) {
        // element is inserted at the end
        list.add(element);
        int parentIndex = (list.indexOf(element))/2;

        while (parentIndex > 0) {
            // check parent is min then child or not
            // if not swipe the parent with the element
            int cmp = element.compareTo(list.get(parentIndex));
            int elementIndex = list.indexOf(element);
            if (cmp < 0) {
                Integer temp = list.get(parentIndex);
                list.set(parentIndex, element);
                list.set(elementIndex, temp);
                parentIndex = (list.indexOf(element))/2;
            } else {
                break;
            }
        }
    }

   /* static int print(List<Integer> list, int k) {
        if (k < list.size()) {
            int child1 = print(list, 2*k);
            int child2 = print(list, 2*k + 1);

            int minimum = Math.min(child1, child2);
            return Math.min(list.get(k), minimum);
        }
        return Integer.MAX_VALUE;
    }*/

    static int print(List<Integer> list) {
        return list.get(1);
    }

    /**
     * @param list
     * @param element
     * To delete element from the array, replace it with last element of an array and remove last element
     * then compare it with it children, if it is more than it children then swap the element.
     */
    static void delete(List<Integer> list, Integer element) {
        int k = 0;
        // find the element in the list
        for (int i = 1; i < list.size(); i ++) {
            if (element.compareTo(list.get(i)) == 0) {
                k = i;
            }
        }
        if (k > 0) {
            // replace with bottom element
            list.set(k, list.get(list.size() - 1));
            // delete the bottom element
            list.remove(list.size() - 1);
            reheapify(list, k);
        }
    }

    static void reheapify(List<Integer> list, int k) {

        while (2*k < list.size()) {

            int child1 = list.get(2*k);
            int min = child1;
            int elementIndex = 2*k;

            if ( (2*k + 1) < list.size() ) {
                int child2 = list.get(2*k + 1);
                if (child2 < child1) {
                    elementIndex ++;
                    min = child2;
                }
            }
            // if child is smaller than parent, then replace the element
            if (min < list.get(k)) {
                Integer temp = list.get(k);
                list.set(k, min);
                list.set(elementIndex, temp);
            } else {
                break;
            }
            k = elementIndex;
        }
    }


}

// We can use Java PriorityQueue implementation for the same
// for Max element we can create max heap