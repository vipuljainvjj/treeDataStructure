package com.vipul.tree.heap;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Median {

    /**
     * @param args
     * The median of a set of integers is the midpoint value of the data set for which an equal number of integers
     * are less than and greater than the value. To find the median, you must first sort your set of integers in non-decreasing order, then:
     *
     * -> If your set contains an odd number of elements, the median is the middle element of the sorted sample. In the sorted set {1,2,3}, 2 is the median.
     * -> If your set contains an even number of elements, the median is the average of the two middle elements of the sorted sample. In the sorted set {1,2,3,4}, (2+3)/2 is the median.
     */
    public static void main(String[] args) {
        List<Integer> a = Stream.iterate(1, i -> i = i + 1).limit(10).collect(Collectors.toList());
        List<Double> medianList = new ArrayList<>();

        // have element less than median
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        // have element more than median
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int i = 0; i < a.size(); i ++) {
            // find the existing median
            Double median = findMedian(maxHeap, minHeap);

            // Insert element according to median
            if (a.get(i) > median) {
                minHeap.add(a.get(i));
            } else {
                maxHeap.add(a.get(i));
            }

            // Rebalance the heaps if the size difference between them is greater than 1
            if (Math.abs(maxHeap.size() - minHeap.size()) > 1) {
                if (maxHeap.size() > minHeap.size()) {
                    minHeap.add(maxHeap.poll());
                } else {
                    maxHeap.add(minHeap.poll());
                }
            }
            medianList.add(findMedian(maxHeap, minHeap));

        }
        System.out.println(medianList);
    }

    private static Double findMedian(PriorityQueue<Integer> maxHeap, PriorityQueue<Integer> minHeap) {
        Double median = 0.0;
        int size = maxHeap.size() + minHeap.size();
        if (size > 0) {
            if (size % 2 == 0) {
                median = (double) (maxHeap.peek() + minHeap.peek()) / 2;
            } else {
                if (maxHeap.size() > minHeap.size()) {
                    median = Double.valueOf(maxHeap.peek());
                } else {
                    median = Double.valueOf(minHeap.peek());
                }
            }
        }
        return median;
    }

}