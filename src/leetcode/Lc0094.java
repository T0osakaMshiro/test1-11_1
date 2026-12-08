package leetcode;

import java.util.ArrayList;
import java.util.List;

public class Lc0094 {

    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> list = new ArrayList<>();

        if(root == null){
            return  new ArrayList<>();
        }

        list.addAll(inorderTraversal(root.left));

        list.add(root.val);

        list.addAll(inorderTraversal(root.right));

        return list;
    }



}
