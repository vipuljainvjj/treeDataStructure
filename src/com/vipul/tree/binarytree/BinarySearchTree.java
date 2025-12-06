package com.vipul.tree.binarytree;

import java.util.LinkedList;

import static java.util.Objects.nonNull;

public class BinarySearchTree {

    public static void main(String[] args) {
        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.add("E");
        linkedList.add("C");
        linkedList.add("B");
        linkedList.add(null);
        linkedList.add(null);
        linkedList.add("A");
        linkedList.add(null);
        linkedList.add(null);
        linkedList.add("R");
        linkedList.add("H");
        linkedList.add(null);
        linkedList.add("M");
        linkedList.add(null);
        linkedList.add(null);
        linkedList.add("X");
        linkedList.add("S");
        linkedList.add(null);
        linkedList.add(null);
        linkedList.add(null);

        Node rootNode = buildBinarySearchTree(linkedList);
        //traverseTree(rootNode);

        //System.out.println(traverseTreeWithIdentation(rootNode));;

        //traverseBST(rootNode);

        /*calNodeLevel(rootNode);
        System.out.println(rootNode);
        System.out.println(treeDiameter(rootNode));*/

        LinkedList<String> subTreeList = new LinkedList<>();
        subTreeList.add("C");
        subTreeList.add("B");
        subTreeList.add(null);
        subTreeList.add(null);
        subTreeList.add("Z");
        subTreeList.add(null);
        subTreeList.add(null);

        Node subNode = buildBinarySearchTree(subTreeList);

        System.out.println(findSubtree(rootNode, subNode));
    }

    static Node buildBinarySearchTree(LinkedList<String> linkedList) {
        if (linkedList.isEmpty()) {
            return null;
        }
        String data = linkedList.remove();
        if (data == null) {
            return null;
        }

        Node newNode = new Node(data);
        newNode.left = buildBinarySearchTree(linkedList);
        newNode.right = buildBinarySearchTree(linkedList);

        return newNode;
    }

    static void traverseTree(Node root) {
        if (root == null) {
            return;
        }
        System.out.println(root.data);
        traverseTree(root.left);
        traverseTree(root.right);
    }

    static String traverseTreeWithIdentation(Node root) {
        if (root == null) {
            return "";
        }
        String left = traverseTreeWithIdentation(root.left);

        String right = traverseTreeWithIdentation(root.right) ;

        String leftIndent = "";
        for (int i = 0; i < left.length(); i ++) {
            if (!(left.charAt(i) == '\n' || left.charAt(i) == '#')) {
                leftIndent += "#";
            }
        }

        String rightIndent = "";
        for (int i = 0; i < right.length(); i ++) {
            if (!(right.charAt(i) == '\n' || right.charAt(i) == '#')) {
                rightIndent += "#";
            }
        }

        String result = leftIndent +  root.data;
        if (!(left == "" && right == "")) {
            result += "\n";
        }
        result += left + rightIndent + right;

        return result;
    }

    static String buildIndent(Node root) {
        String result  = "";

        if (nonNull(root.left)) {
            result += root.left.data;
        }

        if (nonNull(root.right)) {
            result += root.right.data;
        }
        return result;
    }

    static void traverseBST(Node root) {
        LinkedList<Node> nodeList = new LinkedList<>();
        nodeList.add(root);
        nodeList.add(null);
        String result = "";
        while (!nodeList.isEmpty()) {
            Node currentNode = nodeList.remove();
            if (nonNull(currentNode)) {
                result += currentNode.data;
                if (nonNull(currentNode.left)) {
                    nodeList.add(currentNode.left);
                }
                if (nonNull(currentNode.right)) {
                    nodeList.add(currentNode.right);
                }

            } else {
                result += "\n";
                if (!nodeList.isEmpty()) {
                    nodeList.add(null);
                }
            }
        }
        System.out.println(result);
    }

    static int calNodeLevel(Node root) {
        if (root == null) {
            return 0;
        }
        int leftHeight = calNodeLevel(root.left);
        int rightHeight = calNodeLevel(root.right);

        root.leftHeight = leftHeight;
        root.rightHeight = rightHeight;

        return Math.max(leftHeight, rightHeight) + 1;
    }

    static int treeDiameter(Node root) {
        if (root == null) {
            return 0;
        }
        int maxDiameter = root.leftHeight + root.rightHeight + 1;

        int height1 = treeDiameter(root.left);
        int height2 = treeDiameter(root.right);

        return Math.max(Math.max(maxDiameter, height1), height2);
    }

    static boolean findSubtree(Node rootNode, Node subNode) {
        if (subNode == null) {
            return true;
        }

        if (rootNode == null) {
            return false;
        }

        if (rootNode.data == subNode.data) {
            if (isIdentical(rootNode, subNode)) {
                return true;
            }
        }

        boolean leftSubtreeExist = findSubtree(rootNode.left, subNode);
        boolean rightSubtreeExist = findSubtree(rootNode.right, subNode);

        return leftSubtreeExist || rightSubtreeExist;
    }

    static boolean isIdentical(Node rootNode, Node subroot) {
        if (subroot == null && rootNode == null) {
            return true;
        }

        if (subroot == null || rootNode == null) {
            return false;
        }

        if (rootNode.data == subroot.data) {
            if (!isIdentical(rootNode.left, subroot.left)) {
                return false;
            }
            if (!isIdentical(rootNode.right, subroot.right)) {
                return false;
            }
            return true;
        }

        return false;
    }


    static class Node {

        String data;
        Node left;
        Node right;

        int leftHeight;
        int rightHeight;

        Node(String data) {
            this.data = data;
        }
    }

}