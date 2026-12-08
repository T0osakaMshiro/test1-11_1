package leetcode;


import java.util.ArrayList;
import java.util.List;

public class Lc0104 {
    int maxDepth(TreeNode root) {
        if (root == null) return 0;
        return Math.max(maxDepth(root.left), maxDepth(root.right)) + 1;
    }
}
