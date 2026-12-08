package leetcode;

import java.util.ArrayList;
import java.util.List;

public class Lc0102 {


    public List<List<Integer>> levelOrder(TreeNode root) {

        List<List<Integer>> list = new ArrayList<>();
          //所有非null的值new一个list
        List<TreeNode> ls = new ArrayList<>();
        if(root==null){
            return new ArrayList<>();
        }
        ls.add(root);

        return getNode(ls);



    }


    public  static  List<List<Integer>> getNode(List<TreeNode> root){
        //递归求一个list存一层节点
        if(root.isEmpty()){
            return  new ArrayList<>();
        }
        List<Integer> ls = new ArrayList<>();
        List<List<Integer>> list = new ArrayList<>();
        for(TreeNode v : root){
            ls.add(v.val);
        }
        List<TreeNode> s = new ArrayList<>();
        for (TreeNode v :  root){
            if (v.left != null) {
                s.add(v.left);
            }
            if (v.right != null) {
                s.add(v.right);
            }
        }
       list.add(ls);
        list.addAll(getNode(s));
        return list;
    }

}
