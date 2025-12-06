package com.vipul.tree.heap;

import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

import static java.util.Objects.nonNull;

public class PriorityQueueHeapOperation {

    public static void main(String[] args) {
        List<Integer> A = Arrays.asList(2, 7, 4, 6, 3, 6);
        int k = 9;

        // Priority Queue will sort the element according to the natural order
        // while retrieving it will return element with least value according to comparable.
        PriorityQueue<Integer> queue = new PriorityQueue<>(A);
        int requiredIteration = 0;
        //

        while (queue.peek() != null && queue.peek().intValue() < k) {
            // Retrieve the head of the queue which is the minimum element.
            Integer firstMinimum = queue.poll();
            Integer secondMinimum = queue.poll();

            if (nonNull(firstMinimum) && nonNull(secondMinimum)) {
                // based on this formula, calculating new element for a queue, until all the element are greater than threshold(k)
                // as new element is added it is placed as natural order
                int requiredSweet = firstMinimum + (2*secondMinimum);
                queue.add(requiredSweet);
                requiredIteration ++;
            }
        }
        if (queue.size() == 0) {
            requiredIteration = -1;
        }
        System.out.println(requiredIteration);
    }

}
