package problems;

import problems.datastructures.TreeNode;

public class Problem98ValidateBinarySearchTree {

    private static class BstResult {
        Integer min;
        Integer max;
        boolean isBst;

        public BstResult(Integer min, Integer max, boolean isBst) {
            this.min = min;
            this.max = max;
            this.isBst = isBst;
        }
    }

    private boolean isLeaf(TreeNode root) {
        return root != null && root.left == null && root.right == null;
    }


    private BstResult checkBst(TreeNode root) {
        if (root == null) {
            return new BstResult(null, null, true);
        }
        BstResult left = checkBst(root.left);
        BstResult right = checkBst(root.right);
        if (!left.isBst || !right.isBst) {
            return new BstResult(root.val, root.val, false);
        }
        Integer currentMax;
        if (left.max == null) {
            currentMax = right.max;
        } else if (right.max == null) {
            currentMax = left.max;
        } else {
            currentMax = Math.max(left.max, right.max);
        }
        Integer currentMin;
        if (left.min == null) {
            currentMin = right.min;
        } else if (right.min == null) {
            currentMin = left.min;
        } else {
            currentMin = Math.min(left.min, right.min);
        }
        return new BstResult(
                (currentMin == null) ? root.val : Math.min(currentMin, root.val),
                (currentMax == null) ? root.val : Math.max(currentMax, root.val),
                (left.max == null || root.val > left.max) && (right.min == null || root.val < right.min)
        );
    }

    public boolean isValidBST(TreeNode root) {
        return checkBst(root).isBst;
    }
}
