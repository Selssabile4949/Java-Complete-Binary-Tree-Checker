import java.util.LinkedList;
import java.util.Queue;

public class CompleteBinaryTreeChecker {

    // Node class
    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            left = right = null;
        }
    }

    // Method to check if tree is complete
    static boolean isCompleteBinaryTree(Node root) {

        // Empty tree is complete
        if (root == null) {
            return true;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        boolean foundMissingChild = false;

        while (!queue.isEmpty()) {

            Node current = queue.poll();

            // Left child
            if (current.left != null) {

                // If we already found a missing child before
                if (foundMissingChild) {
                    return false;
                }

                queue.add(current.left);

            } else {
                foundMissingChild = true;
            }

            // Right child
            if (current.right != null) {

                if (foundMissingChild) {
                    return false;
                }

                queue.add(current.right);

            } else {
                foundMissingChild = true;
            }
        }

        return true;
    }

    // Main method
    public static void main(String[] args) {

        // Complete Binary Tree example
        Node root1 = new Node(1);
        root1.left = new Node(2);
        root1.right = new Node(3);
        root1.left.left = new Node(4);
        root1.left.right = new Node(5);
        root1.right.left = new Node(6);

        if (isCompleteBinaryTree(root1)) {
            System.out.println("Tree 1 is a Complete Binary Tree.");
        } else {
            System.out.println("Tree 1 is NOT a Complete Binary Tree.");
        }

        // Non-complete Binary Tree example
        Node root2 = new Node(1);
        root2.left = new Node(2);
        root2.right = new Node(3);
        root2.left.left = new Node(4);
        root2.right.right = new Node(5);

        if (isCompleteBinaryTree(root2)) {
            System.out.println("Tree 2 is a Complete Binary Tree.");
        } else {
            System.out.println("Tree 2 is NOT a Complete Binary Tree.");
        }
    }
}