package binarysearchtree;

import com.sun.source.tree.Tree;
import commons.TreeBuilder;
import commons.TreeNode;
import java.util.Stack;

/**
 * Finds the node immediately following a target value in an in-order traversal
 * (left subtree, node, right subtree).
 *
 * <p>For a binary search tree with distinct values, this is the smallest value
 * greater than the target, provided the target exists in the tree. For example,
 * in a tree whose in-order values are {@code [1, 2, 3, 4, 5, 6]}, the successor
 * of {@code 4} is the node containing {@code 5}; {@code 6} has no successor.
 *
 * <p>The implementation uses an explicit stack instead of recursion and does
 * not modify the tree. It does not validate or rely on BST ordering: on an
 * arbitrary binary tree, it returns the next node in traversal order, which
 * need not have a greater value.
 *
 * <h2>Example used in main</h2>
 * The array {@code [5, 3, 6, 2, 4, 7, 8, 1]} builds the following tree:
 * <pre>{@code
 *         5
 *       /   \
 *      3     6
 *     / \   / \
 *    2   4 7   8
 *   /
 *  1
 *
 * In-order: 1 -> 2 -> 3 -> 4 -> 5 -> 7 -> 6 -> 8
 * }</pre>
 * <p>For target {@code 5}, the successor is {@code 7}: after visiting the root,
 * traversal enters its right subtree and visits that subtree's leftmost node.
 * This sample is not a valid BST because {@code 7} is the left child of
 * {@code 6}. It therefore demonstrates traversal order rather than sorted order.
 */
public class BSTInOrderSuccessor {

  /**
   * Builds a sample binary tree and prints the in-order successor of {@code 5}.
   * The sample is not a valid BST, so the result illustrates traversal order.
   *
   * @param args command-line arguments (unused)
   */
  public static void main(String[] args) {
    Integer[] a = new Integer[]{5,3,6,2,4,7,8,1};
    TreeNode root = TreeBuilder.buildTree(a);
    BSTInOrderSuccessor successor = new BSTInOrderSuccessor();
    int target= 5;
    TreeNode inOrderSuccessor = successor.getInOrderSuccessor(root,target);
    if(inOrderSuccessor == null) {
      System.out.println("No in order successor of target "+target);
    }
    else {
      System.out.println("In order successor of target "+target+" is "+inOrderSuccessor.val);
    }
  }

  /**
   * Returns the node visited immediately after the first node whose value
   * equals {@code target} in an in-order traversal.
   *
   * <p>Matching is by integer value, not node identity. If duplicate values are
   * present, the successor of the first match is returned and may have the same
   * value. An absent target yields {@code null}, even if greater values exist.
   *
   * <h4>Algorithm</h4>
   * <ol>
   *   <li>Start at {@code root} with an empty stack and no previous node.</li>
   *   <li>Push the current node and keep moving left until there is no left
   *       child. The stack saves ancestors to visit after their left subtrees.</li>
   *   <li>Pop the stack to visit the next node in in-order sequence. If
   *       {@code prev} holds the target value, return the node just popped:
   *       it immediately follows the target.</li>
   *   <li>Otherwise, save the visited node in {@code prev}, move to its right
   *       child, and repeat the left descent and visit steps.</li>
   *   <li>When both the current node and stack are empty, traversal is complete.
   *       Return {@code null} because no successor was found.</li>
   * </ol>
   *
   * <p>This works because the stack visits each left subtree before its parent,
   * and each parent before its right subtree. Thus {@code prev} is always the
   * node immediately preceding the current visit. Checking {@code prev}, rather
   * than returning when the target itself is visited, finds the next node.
   *
   * <p>For the illustrated tree and target {@code 5}, the initial left descent
   * pushes {@code [5, 3, 2, 1]} (bottom to top). Visits proceed through
   * {@code 1, 2, 3, 4, 5}. After visiting {@code 5}, {@code prev} refers to it;
   * traversal moves right to {@code 6}, then pushes {@code 6} and {@code 7}
   * while descending left. Popping {@code 7} finds {@code prev.val == target},
   * so the method returns the node containing {@code 7}.
   *
   * <p>Worst-case time is O(n) and auxiliary space is O(h), where n is the number
   * of nodes and h is the tree height. The traversal stops once a successor is
   * found. The returned node is an existing node in the input tree.
   *
   * @param root tree root; may be {@code null} for an empty tree
   * @param target value to find; must be non-null
   * @return the successor node, or {@code null} if the tree is empty, the target
   *     is absent, or the first matching node is last in traversal order
   * @throws NullPointerException if {@code target} is null and the traversal
   *     reaches a second node, where the first value comparison unboxes it
   */
  public TreeNode getInOrderSuccessor(TreeNode root, Integer target) {
    TreeNode node = root;
    TreeNode prev = null;
    Stack<TreeNode> stack = new Stack<>();
    while(node != null || ! stack.isEmpty()) {
      while(node != null) {
        stack.push(node);
        node = node.left;
      }
      node = stack.pop();
      if(prev != null && prev.val == target) {
        return node;
      }
      prev = node;
      node = node.right;

    }
    return null;
  }
}
