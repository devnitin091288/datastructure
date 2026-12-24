package tree.binarysearchtree;

import tree.commons.TreeBuilder;
import tree.commons.TreeNode;
import java.util.Stack;

public class BinarySearchIterator {

  public static void main(String[] args) {
    Integer[] a = new Integer[]{5,1,4,null,null,3,6};
    TreeNode root = TreeBuilder.buildTree(a);

    BinarySearchIterator binarySearchIterator = new BinarySearchIterator(root);
    while(binarySearchIterator.hasNext()){
      System.out.println("Next number is "+binarySearchIterator.next());
    }

  }

  private Stack<TreeNode> stack;

  BinarySearchIterator(TreeNode root) {
    this.stack = new Stack<>();
    this.buildLeft(root);
  }

  public int next(){
    TreeNode current = this.stack.pop();
    if(current.right != null){
      this.buildLeft(current.right);
    }
    return current.val;
  }

  public boolean hasNext(){
    return !this.stack.isEmpty();
  }


  private void buildLeft(TreeNode node) {
    while(node != null){
      stack.push(node);
      node = node.left;
    }
  }

}
