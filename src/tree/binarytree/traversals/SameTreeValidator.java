package tree.binarytree.traversals;

import tree.commons.TreeBuilder;
import tree.commons.TreeNode;

/**
 * Checks whether two binary trees have identical structure and equal values
 * at corresponding positions. The nodes need not be the same objects.
 *
 * <h2>Example used in main</h2>
 * The arrays {@code a = [11, 15, 18, null, null, 21]} and
 * {@code b = [11, 15, 18, null, null, 21, 22]} build these trees:
 * <pre>{@code
 *       Tree a             Tree b
 *         11                 11
 *        /  \               /  \
 *       15  18             15  18
 *           /                  / \
 *          21                 21 22
 * }</pre>
 * <p>The result is {@code false}. The roots and left subtrees match, as do
 * the nodes containing {@code 18} and their left children containing {@code 21}.
 * However, the right child of {@code 18} is missing in tree a and contains
 * {@code 22} in tree b. The program prints {@code Is same tree false}.
 */
public class SameTreeValidator {

  /**
   * Builds the two illustrated trees and prints whether they are identical.
   *
   * @param args command-line arguments (unused)
   */
  public static void main(String[] args) {
    Integer[] a = new Integer[]{11,15,18,null,null,21};
    Integer[] b = new Integer[]{11,15,18,null,null,21,22};
    TreeNode r1 = TreeBuilder.buildTree(a);
    TreeNode r2 = TreeBuilder.buildTree(b);
    SameTreeValidator validator = new SameTreeValidator();
    System.out.println("Is same tree "+ validator.isSameTree(r1,r2));
  }

  /**
   * Compares the values and structure of two trees without modifying them.
   *
   * <h4>Algorithm</h4>
   * <ol>
   *   <li>If both nodes are null, their empty subtrees match: return true.</li>
   *   <li>If exactly one node is null, their structures differ: return false.</li>
   *   <li>If the node values differ, return false.</li>
   *   <li>Compare the left subtrees and then the right subtrees recursively.
   *       Return true only if both pairs match. The logical AND short-circuits,
   *       so a left-subtree mismatch skips the right-subtree comparison.</li>
   * </ol>
   * <p>Matching roots plus matching left and right subtrees establish equality
   * for the whole tree. Comparing corresponding positions also detects shape
   * differences that comparing only a list of values could miss.
   *
   * <p>Worst-case time is O(n), where n is the larger input node count; comparison
   * may stop earlier on a mismatch. Recursion uses O(h) auxiliary space, where
   * h is the larger tree height. Deeply skewed trees may exhaust the call stack.
   *
   * @param r1 first tree root; may be {@code null}
   * @param r2 second tree root; may be {@code null}
   * @return true if both trees are empty or have equal values at every
   *     corresponding position and identical structure; false otherwise
   */
  public boolean isSameTree(TreeNode r1, TreeNode r2) {
    return isSameTreeRecursive(r1, r2);
  }

  /**
   * Applies the null and value checks at one pair of corresponding nodes,
   * then delegates subtree comparisons through {@link #isSameTree}.
   *
   * @param r1 current node in the first tree
   * @param r2 corresponding node in the second tree
   * @return whether the subtrees rooted at these nodes match
   */
  private boolean isSameTreeRecursive(TreeNode r1, TreeNode r2) {
    if(r1 == null && r2 == null) {
      return true;
    }
    else if(r1 == null || r2 == null) {
      return false;
    }
    else if(r1.val != r2.val){
      return false;
    }
    return isSameTree(r1.left,r2.left) && isSameTree(r1.right, r2.right);
  }

}
