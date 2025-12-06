package com.vipul.tree.binarytree;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;

public class BinarySearchTreeOperation {

    static Node parentNode;
    static class Node {

        private String key;
        private Integer value;
        private Integer N;
        private Node left;
        private Node right;

        Node(String key, Integer value, Integer N) {
            this.key = key;
            this.value = value;
            this.N = N;
        }
    }

    static Node put(Node node, String key, Integer value) {
        if (node == null) {
            return new Node(key, value, 1);
        }

        int cmp = key.compareTo(node.key);
        if (cmp > 0) {
            node.right = put(node.right, key, value);
        } else if (cmp < 0) {
            node.left = put(node.left, key, value);
        } else {
            node.value = value;
        }
        node.N = treeSize(node.left) + treeSize(node.right) + 1;
        return node;
    }

    /*static Node get(Node node) {

    }*/

    static int treeSize(Node node) {
        if (Objects.nonNull(node)) {
            return node.N;
        }
        return 0;
    }

    static String inOrderTraverse(Node node) {
        String str = "";
        if (node == null) {
            return "";
        }
        str += inOrderTraverse(node.left);
        str += String.valueOf(node.key);
        str += inOrderTraverse(node.right);

        return str;
    }

    // to find the largest value in BST less than or equal to key
    static Node floor(Node node, String key) {

        if (node == null) {
            return null;
        }

        int cmp = key.compareTo(node.key);

        if (cmp == 0) {
            return node;
        } else if (cmp < 0) {
            return floor(node.left, key);
        }
        if (cmp > 0) {
            Node n = floor(node.right, key);
            if (n != null) {
                return n;
            } else {
                return node;
            }

        }



        return node;
    }

    public static void main(String[] args) {
//        List<String> list = Arrays.asList("B", "D", "Q", "M", "A", "I", "Z", "E", "R");
        List<String> list = Arrays.asList("S", "E", "A", "R", "C", "H", "M", "X");

        IntStream.range(0, list.size())
                 .forEach(i -> {
                     if (parentNode == null) {
                         parentNode =  new Node(list.get(i), i, 1);
                     } else {
                         put(parentNode, list.get(i), i);
                     }
                 });

        System.out.println(parentNode);

//        System.out.println(inOrderTraverse(parentNode));

        System.out.println(floor(parentNode, "T").key);

    }

}