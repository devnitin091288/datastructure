package tree.commons;

import java.util.ArrayDeque;
import java.util.Deque;

public class TreeBuilder {

  public static TreeNode buildTree(Integer[] a){
    int len = a.length;
    if(len == 0 ){
      return null;
    }

    TreeNode root = new TreeNode(a[0]);

    Deque<TreeNode> prevStack = new ArrayDeque<>();
    prevStack.addLast(root);
    int i = 1;
    while(i<len) {
      Deque<TreeNode> currentStack = new ArrayDeque<>();
      while(!prevStack.isEmpty()) {
        TreeNode node = prevStack.pollLast();

        if(a[i] != null) {
          TreeNode leftNode=new TreeNode(a[i]);

          node.left = leftNode;
          currentStack.addLast(leftNode);
        }
        i++;
        if(i<len && a[i] != null){
          TreeNode rightNode = new TreeNode(a[i]);

          node.right = rightNode;
          currentStack.addLast(rightNode);
        }
        i++;
        if(i>=len) {
          break;
        }
      }

      while(!currentStack.isEmpty()) {
        prevStack.addLast(currentStack.pollLast());
      }
    }
    return root;
  }

}
