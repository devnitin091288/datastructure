package tree.binarytree.traversals.recursive;

import java.util.ArrayList;
import java.util.List;
import tree.commons.TreeBuilder;
import tree.commons.TreeNode;

/**
 * Collects the nodes of a binary tree in post-order (left-right-root).
 *
 * <p>Each parent is recorded only after both of its subtrees. Recursion applies
 * this same rule to every subtree, completing the left side before the right.
 *
 * <h2>Example used in main</h2>
 * The array {@code [10, 9, -10, 11, null, 16, 21, null, 15, 18, null, null, 19]}
 * builds this tree; {@code null} entries represent missing children:
 * <pre>{@code
 *           10
 *          /  \
 *         9   -10
 *        /    / \
 *       11   16  21
 *         \  /     \
 *         15 18    19
 * }</pre>
 * <p>The collected node values are {@code [15, 11, 9, 18, 16, 19, 21, -10, 10]}.
 */
public class PostOrder {
  /**
   * Builds the illustrated sample tree and prints the collected list.
   * Since {@link TreeNode} does not override {@code toString()}, the list shows
   * object representations rather than the value sequence documented above.
   *
   * @param args command-line arguments (unused)
   */
  public static void main(String[] args) {
    Integer[] a = new Integer[]{10,9,-10,11,null,16,21,null,15,18,null,null,19};
    TreeNode root = TreeBuilder.buildTree(a);

    PostOrder postOrder = new PostOrder();
    List<TreeNode> l = new ArrayList<>();
    postOrder.traverse(root,l);
    l.stream().map(e -> e.val).forEach(System.out::println);
  }

  /**
   * Appends existing nodes to the supplied list in post-order (left-right-root).
   *
   * <h4>Algorithm</h4>
   * <ol>
   *   <li>If the current node is null, return without adding anything.</li>
   *   <li>Recursively visit the left subtree.</li>
   *   <li>Recursively visit the right subtree.</li>
   *   <li>Append the current node after both subtrees have been visited.</li>
   * </ol>
   * <p>The null check ends each branch. Every non-null node is appended once,
   * and recursive calls preserve the stated order within each subtree.
   * Existing list entries are retained, and the input tree is not modified.
   *
   * <p>Time is O(n), assuming constant-time list append, and recursion uses O(h)
   * auxiliary space for n nodes and height h. The appended output uses O(n)
   * space. A skewed tree has h = n and may exhaust the Java call stack.
   *
   * @param node subtree root; {@code null} leaves the list unchanged
   * @param treeNodeList mutable destination list that supports appending
   * @throws NullPointerException if the list is null and the subtree is nonempty
   * @throws UnsupportedOperationException if the list does not support appending
   */
  public void traverse(TreeNode node, List<TreeNode> treeNodeList) {
    if(node == null) {
      return ;
    }
    traverse(node.left,treeNodeList);
    traverse(node.right,treeNodeList);
    treeNodeList.add(node);
  }

}
