class Node {
    int data;
    Node left, right;
    Node(int item) {
        data = item;
        left = right = null;
    }
}

public class Solution {
    Node root;

    // Method to print the perimeter of the binary tree
    void printPerimeter(Node node) {
        if (node != null) {
            System.out.print(node.data + " ");

            // Print left boundary (excluding the leaf node)
            printLeftBoundary(node.left);

            // Print leaf nodes
            printLeaves(node.left);
            printLeaves(node.right);

            // Print right boundary (excluding the leaf node)
            printRightBoundary(node.right);
        }
    }

    // Helper method to print the left boundary of the tree
    void printLeftBoundary(Node node) {
        if (node != null) {
            if (node.left != null) {
                System.out.print(node.data + " ");
                printLeftBoundary(node.left);
            } else if (node.right != null) {
                System.out.print(node.data + " ");
                printLeftBoundary(node.right);
            }
        }
    }

    // Helper method to print all leaf nodes of the tree
    void printLeaves(Node node) {
        if (node != null) {
            printLeaves(node.left);
            if (node.left == null && node.right == null) {
                System.out.print(node.data + " ");
            }
            printLeaves(node.right);
        }
    }

    // Helper method to print the right boundary of the tree
    void printRightBoundary(Node node) {
        if (node != null) {
            if (node.right != null) {
                printRightBoundary(node.right);
                System.out.print(node.data + " ");
            } else if (node.left != null) {
                printRightBoundary(node.left);
                System.out.print(node.data + " ");
            }
        }
    }

    public static void main(String[] args) {
        // Example usage:
        Solution sol = new Solution();
        sol.root = new Node(20);
        sol.root.left = new Node(8);
        sol.root.right = new Node(22);
        sol.root.left.left = new Node(4);
        sol.root.left.right = new Node(12);
        sol.root.left.right.left = new Node(10);
        sol.root.left.right.right = new Node(14);
        sol.root.right.right = new Node(25);

        // Print the perimeter of the binary tree
        sol.printPerimeter(sol.root);
    }
}