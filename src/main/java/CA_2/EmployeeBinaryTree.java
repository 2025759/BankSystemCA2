package CA_2;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/** Binary tree — level-order insert and display. */
public class EmployeeBinaryTree {

    public static final int MINIMUM_RECORDS = 20;

    private TreeNode root;

    public void buildFromRecords(ArrayList<ApplicantRecord> records) {
        root = null;
        for (ApplicantRecord record : records) {
            insertLevelOrder(record);
        }
    }

    private void insertLevelOrder(ApplicantRecord record) {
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
        return height(root);
    }

    private int height(TreeNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(height(node.getLeft()), height(node.getRight()));
    }

    public void displayLevelOrderTraversal() {
        if (root == null) {
            System.out.println("Tree is empty.");
            return;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        int n = 1;

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();
            ApplicantRecord r = current.getData();
            System.out.println(n + ". " + r.getFullName()
                    + " | " + r.getJobTitle() + " | " + r.getDepartment());
            n++;
            if (current.getLeft() != null) {
                queue.add(current.getLeft());
            }
            if (current.getRight() != null) {
                queue.add(current.getRight());
            }
        }
    }
}
