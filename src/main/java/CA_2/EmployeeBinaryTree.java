package CA_2;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Binary tree for bank employee hierarchy.
 * Level-order insertion and BFS search (from original Management class logic).
 */
public class EmployeeBinaryTree {

    public static final int MINIMUM_RECORDS = 20;

    private TreeNode root;

    public EmployeeBinaryTree() {
        this.root = null;
    }

    public void buildFromRecords(ArrayList<ApplicantRecord> records) {
        root = null;
        for (ApplicantRecord record : records) {
            insertLevelOrder(record);
        }
    }

    public void insertLevelOrder(ApplicantRecord record) {
        TreeNode newNode = new TreeNode(record);

        if (root == null) {
            root = newNode;
            return;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();

            if (current.getLeft() == null) {
                current.setLeft(newNode);
                return;
            }
            if (current.getRight() == null) {
                current.setRight(newNode);
                return;
            }

            queue.add(current.getLeft());
            queue.add(current.getRight());
        }
    }

    public TreeNode getRoot() {
        return root;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public int getNodeCount() {
        return countNodes(root);
    }

    private int countNodes(TreeNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + countNodes(node.getLeft()) + countNodes(node.getRight());
    }

    public int getHeight() {
        return calculateHeight(root);
    }

    private int calculateHeight(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int leftHeight = calculateHeight(node.getLeft());
        int rightHeight = calculateHeight(node.getRight());
        return 1 + Math.max(leftHeight, rightHeight);
    }

    public void displayLevelOrderTraversal() {
        if (root == null) {
            System.out.println("Tree is empty.");
            return;
        }

        System.out.println("Level-order traversal:");
        System.out.println("------------------------------------------");

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        int position = 1;

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();
            ApplicantRecord record = current.getData();

            System.out.println(position + ". " + record.getFullName()
                    + " | Manager Type: " + record.getJobTitle()
                    + " | Department: " + record.getDepartment());

            position++;

            if (current.getLeft() != null) {
                queue.add(current.getLeft());
            }
            if (current.getRight() != null) {
                queue.add(current.getRight());
            }
        }

        System.out.println("------------------------------------------");
    }

    /** Search the binary tree by employee first name (BFS). */
    public ApplicantRecord searchByFirstName(String name) {
        if (root == null || name == null) {
            return null;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node.getData().getFirstName().equalsIgnoreCase(name.trim())) {
                return node.getData();
            }
            if (node.getLeft() != null) {
                queue.add(node.getLeft());
            }
            if (node.getRight() != null) {
                queue.add(node.getRight());
            }
        }
        return null;
    }
}
