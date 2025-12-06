package com.vipul.tree.binarytree;

public class BinaryTree {

    static int index = -1;

    /**
     * represent Node of Binary Tree
     */
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {
        //int[] nodeValues = {1, 2, 4, 7, -1, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        int[] nodeValues = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        Node root = preOrder(nodeValues);

        /*int i = height1(root.left, 1);
        int j = height1(root.right, 1);
        int height = Math.max(i, j) + 1;

        System.out.println(height);*/
        System.out.println(height(root));
    }

    static Node preOrder(int[] nodeValues) {
        index ++;
        if (nodeValues[index] == -1) {
            return null;
        }

        Node myNode = new Node(nodeValues[index]);
        myNode.left =  preOrder(nodeValues);
        myNode.right = preOrder(nodeValues);

        return myNode;
    }

    static int height(Node root) {
        if (root == null) {
            return 0;
        }

        int leftHeight = height(root.left);
        int rightHeight = height(root.right);
        int myHeight = Math.max(leftHeight, rightHeight) + 1;
        return myHeight;
    }

    static int height1(Node root, int totalHeight) {
        if (root == null) {
            return 0;
        }

        int leftHeight = height1(root.left, totalHeight);
        int rightHeight = height1(root.right, totalHeight);

        if (leftHeight - totalHeight != -1 || rightHeight - totalHeight != -1) {
            totalHeight += Math.max(leftHeight, rightHeight);
        }
        return totalHeight;
    }


}