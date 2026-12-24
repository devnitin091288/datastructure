package tree.binarysearchtree;

import tree.commons.TreeBuilder;
import tree.commons.TreeNode;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * A binary search tree (BST) is a binary tree whose ordering rule applies to
 * entire subtrees, not just immediate children. Under the strict definition,
 * every value in a node's left subtree is smaller than the node's value and
 * every value in its right subtree is larger. Both subtrees must also be BSTs.
 * This ordering lets a search discard one subtree at each step, taking O(h)
 * time for tree height h: O(log n) when balanced and O(n) when skewed.
 *
 * <p>All three validators enforce strict ordering: duplicate values are invalid.
 * An empty tree is valid.
 *
 * <p>The bounds approach carries an exclusive interval (low, high) inherited
 * from ancestors. The inorder approaches instead check that visiting left
 * subtree, current node, then right subtree produces strictly increasing values.
 * This is equivalent to the BST rule: every left-subtree value appears before
 * its node and must be smaller; every right-subtree value appears after it and
 * must be larger. Checking adjacent values is sufficient by transitivity.
 *
 * <p>Examples in level-order notation (null denotes a missing child):
 * valid: [2,1,3], [10,9,19,-5,null,17,21];
 * invalid: [10,10,19] (duplicate), [5,1,4,null,null,3,6],
 * [10,0,25,-1,21,16,32] (21 is in 10's left subtree).
 *
 * <p>All approaches take O(n) worst-case time. The bounds and iterative inorder
 * approaches use O(h) auxiliary space, where h is tree height: O(log n) when
 * balanced and O(n) when skewed. Storing the inorder list uses O(n) space.
 */
public class ValidateBinarySearchTree {
  public static void main(String[] args) {
    Integer[] a = new Integer[]{5,1,4,null,null,3,6};
    TreeNode root = TreeBuilder.buildTree(a);
    ValidateBinarySearchTree validateBinarySearchTree = new ValidateBinarySearchTree();
    //boolean res = validateBinarySearchTree.validateBinarySearchTree(root,Long.MIN_VALUE, Long.MAX_VALUE);
    // boolean res = validateBinarySearchTree.validateBinarySearchTreeWithInOrderTraversal(root);
    boolean res = validateBinarySearchTree.validateBSTWithInOrderIterative(root);
    System.out.println("Is binary search tree "+res);
  }

  /**
   * Checks that each value lies strictly between its inherited bounds.
   * Start with Long.MIN_VALUE and Long.MAX_VALUE so every int value, including
   * Integer.MIN_VALUE and Integer.MAX_VALUE, can be a valid node value.
   * The left subtree receives (low, node.val); the right receives (node.val, high).
   *
   * <p>For [10,0,25,-1,21,16,32], node 21 inherits (0, 10), so it is rejected
   * even though it is greater than its immediate parent 0. Keeping ancestor
   * bounds is what makes this stronger than checking only parent-child pairs.
   * The && operator skips the right subtree if the left subtree is invalid.
   *
   * <p>Time: O(n) worst case. Auxiliary recursion space: O(h).
   */
  private boolean validateBinarySearchTree(TreeNode node, long low, long high){
    // Empty subtrees satisfy the ordering rule.
    if(node == null) return true;
    // Exclusive bounds represent the constraints inherited from all ancestors.
    if(node.val <= low || node.val >= high) {
      return false;
    }
    // Tighten the appropriate bound while preserving the other ancestor bound.
    return validateBinarySearchTree(node.left, low, node.val) &&
        validateBinarySearchTree(node.right, node.val, high);
  }

  /**
   * Collects the inorder traversal, then checks each adjacent pair.
   * A strict BST produces a strictly increasing sequence; previous >= current
   * indicates either a duplicate or an ordering violation.
   *
   * <p>Time: O(n) to collect and O(n) to check, hence O(n) overall.
   * Auxiliary space: O(n) for the list plus O(h) for recursion, hence O(n).
   */
  private boolean validateBinarySearchTreeWithInOrderTraversal(TreeNode root) {
    List<Integer> walk = new ArrayList<>();
    prepareInOrderWalk(root, walk);
    boolean isBst = true;
    for(int i=1;i<walk.size();i++){
      if(walk.get(i-1) >= walk.get(i)) {
        return false;
      }
    }
    return isBst;
  }

  private void prepareInOrderWalk(TreeNode node, List<Integer> list) {
    if(node==null){
      return;
    }
    prepareInOrderWalk(node.left,list);
    list.add(node.val);
    prepareInOrderWalk(node.right,list);
  }

  /**
   * Performs inorder traversal with an explicit stack and remembers only the
   * previously visited node. Push the left path, pop and visit its next node,
   * then explore that node's right subtree.
   *
   * <p>Each visited value must be greater than the previous value. By
   * transitivity, it is then greater than every earlier value, so a complete
   * list is unnecessary. For example, [10,5,15,null,12] yields inorder values
   * [5,12,10,15]; comparing 10 with 12 catches the ancestor violation.
   * A null previous node handles the first visit without an integer sentinel.
   *
   * <p>Time: O(n), since each node is pushed and popped once. Auxiliary space:
   * O(h) for the stack plus O(1) for the previous-node reference.
   */
  private boolean validateBSTWithInOrderIterative(TreeNode root) {
    TreeNode node = root;
    TreeNode prev = null;
    Stack<TreeNode> stack = new Stack<>();
    while(node != null || !stack.isEmpty()) {
      while (node != null) {
        stack.push(node);
        node = node.left;
      }
      node = stack.pop();
      if(prev != null && prev.val >= node.val) {
        return false;
      }
      prev = node;
      node = node.right;
    }
    return true;
  }

}
