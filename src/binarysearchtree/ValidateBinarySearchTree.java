package binarysearchtree;

import commons.TreeBuilder;
import commons.TreeNode;

public class ValidateBinarySearchTree {
  /*
      BST : [2,1,3], [10,10,19,-5,null,17,21]
      Non-BST : [5,1,4,null,null,3,6] [10,0,25,-1,21,16,32]
   */
  public static void main(String[] args) {
    Integer[] a = new Integer[]{10,0,25,-1,21,16,32};
    TreeNode root = TreeBuilder.buildTree(a);
    ValidateBinarySearchTree validateBinarySearchTree = new ValidateBinarySearchTree();
    boolean res = validateBinarySearchTree.validateBinarySearchTree(root,Integer.MIN_VALUE, Integer.MAX_VALUE);
    System.out.println("Is binary search tree "+res);
  }

  private boolean validateBinarySearchTree(TreeNode node, int low, int high){
    if(node == null) return true;
    if(node.val < low || node.val > high) {
      return false;
    }
    return validateBinarySearchTree(node.left, low, node.val) &&
        validateBinarySearchTree(node.right, node.val, high);
  }

}
