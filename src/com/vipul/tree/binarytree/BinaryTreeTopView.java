package com.vipul.tree.binarytree;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class BinaryTreeTopView {

    /*
       store the top view position of Node in map with position as the key and node.data as value
       root is at position zero
       left top view will have negative movement
       right top view have postive movement
    */
    static Map<Integer, Integer> positionMap = new HashMap<>();

    /*
        Node that occur close to root will be visible if two node occur at same height
     */
    static Map<Integer, Integer> heightMap = new HashMap<>();

    public static void main(String[] args) {
        Node root = null;
        List<Integer> myList = Arrays.asList(37,23,108,59,86,64,94,14,105,17,111,65,55,31,79,97,78,25,50,22,66,46,104,98,81,90,68,40,103,77,74,18,69,82,41,4,
                48,83,67,6,2,95,54,100,99,84,34,88,27,72,32,62,9,56,109,115,33,15,91,29,85,114,112,20,26,30,93,96,87,42,38,60,7,73,35,12,10,57,80,13,52,44,16,
                70,8,39,107,106,63,24,92,45,75,116,5,61,49,101,71,11,53,43,102,110,1,58,36,28,76,47,113,21,89,51,19,3);
//      List<Integer> myList = Arrays.asList(1, 14, 3, 7, 4, 5 ,15 ,6 ,13, 10, 11 ,2 ,12 ,8, 9);
        for (int i = 0; i < myList.size(); i ++) {
            root = insert(root, myList.get(i));
        }
        // root at movement zero
        topView(root, 0);
        System.out.println(positionMap.keySet().stream().sorted().map(positionMap::get).map(String::valueOf).collect(Collectors.joining(" ")));
    }

    static void topView(Node currentNode, int movement) {
        if (currentNode == null) {
            return;
        }
        // if the map contains node at that position check height of the node, which ever is close to root consider that
        if (positionMap.containsKey(Integer.valueOf(movement))) {
            int height = heightMap.get(Integer.valueOf(movement));
            if (currentNode.height < height) {
                positionMap.put(movement, currentNode.data);
                heightMap.put(movement, currentNode.height);
            }
        } else {
            positionMap.put(movement, currentNode.data);
            heightMap.put(movement, currentNode.height);
        }
        // for each node check, the right child and left child by increasing & decreasing the movement
        int rightMovement = movement + 1;
        int leftMovement = movement - 1;
        topView(currentNode.right, rightMovement);
        topView(currentNode.left, leftMovement);
    }

    public static Node insert(Node root, int data) {
        if(root == null) {
            return new Node(data);
        }
        Node cur;
        if(data <= root.data) {
            cur = insert(root.left, data);
            root.left = cur;
            // increase the height by 1 if new node is inserted
            cur.height = root.height + 1;
        } else {
            cur = insert(root.right, data);
            root.right = cur;
            // increase the height by 1 if new node is inserted
            cur.height = root.height + 1;
        }
        return root;
    }

    static class Node {
        int data;
        Node left;
        Node right;
        int height;

        Node(int data) {
            this.data = data;
        }
    }

}