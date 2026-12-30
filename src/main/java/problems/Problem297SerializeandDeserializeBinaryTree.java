package problems;

import problems.datastructures.TreeNode;

import java.util.*;

public class Problem297SerializeandDeserializeBinaryTree {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        if (root == null) {
            return sb.toString();
        }
        sb.append(root.val);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            int count = queue.size();
            StringBuilder level = new StringBuilder();
            boolean hasNonNull = false;
            for (int i = 0; i < count; i++) {
                TreeNode node = queue.poll();
                if (node.left != null) {
                    level.append(node.left.val);
                    queue.add(node.left);
                    hasNonNull = true;
                } else {
                    level.append('_');
                }
                level.append(';');
                if (node.right != null) {
                    level.append(node.right.val);
                    queue.add(node.right);
                    hasNonNull = true;
                } else {
                    level.append('_');
                }
                level.append(';');
            }
            if (hasNonNull) {
                sb.append('#').append(level);
            }
        }
        return sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if (data == null || data.isEmpty()) {
            return null;
        }
        String[] levels = data.split("#");
        TreeNode root = new TreeNode(Integer.parseInt(levels[0]));
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        int levelIndex = 1;
        while (levelIndex < levels.length && !queue.isEmpty()) {
            String[] items = levels[levelIndex].split(";");
            int count = queue.size();
            int idx = 0;
            for (int i = 0; i < count; i++) {
                TreeNode node = queue.poll();
                String leftStr = items[idx++];
                String rightStr = items[idx++];
                if (!leftStr.equals("_")) {
                    TreeNode left = new TreeNode(Integer.parseInt(leftStr));
                    node.left = left;
                    queue.add(left);
                }
                if (!rightStr.equals("_")) {
                    TreeNode right = new TreeNode(Integer.parseInt(rightStr));
                    node.right = right;
                    queue.add(right);
                }
            }
            levelIndex++;
        }
        return root;
    }
}
