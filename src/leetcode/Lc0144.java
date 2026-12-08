package leetcode;

import java.util.ArrayList;
import java.util.List;

public class Lc0144 {

        public List<Integer> preorderTraversal(TreeNode root) {

            List<Integer> list = new ArrayList<>();

            if(root == null){
                return  new ArrayList<>();
            }
            list.add(root.val);

            list.addAll(preorderTraversal(root.left));

            list.addAll(preorderTraversal(root.right));

            return list;
        }

}
