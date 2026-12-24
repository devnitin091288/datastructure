package tree.binarytree.traversals.recursive;

import java.util.ArrayList;
import java.util.List;
import tree.commons.TreeBuilder;
import tree.commons.TreeNode;

/**
 * Collects the nodes of a binary tree in in-order (left-root-right).
 *
 * <p>Each node is recorded after its left subtree and before its right subtree.
 * Recursion applies this same rule to every subtree. For a binary search tree,
 * this produces values in sorted order; an arbitrary binary tree, such as the
 * example below, need not produce a sorted sequence.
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
 * <p>The collected node values are {@code [11, 15, 9, 10, 18, 16, -10, 21, 19]}.
 */
public class InOrder {

  /**
   * Builds the illustrated sample tree and prints each collected value
   * on its own line in in-order sequence.
   *
   * @param args command-line arguments (unused)
   */
  public static void main(String[] args) {
    Integer[] a = new Integer[]{10,9,-10,11,null,16,21,null,15,18,null,null,19};
    TreeNode root = TreeBuilder.buildTree(a);

    InOrder inOrder = new InOrder();
    List<TreeNode> l = new ArrayList<>();
    inOrder.traverse(root,l);
    l.stream().map(e -> e.val).forEach(System.out::println);
  }

  /**
   * Appends existing nodes to the supplied list in in-order (left-root-right).
   *
   * <h4>Algorithm</h4>
   * <ol>
   *   <li>If the current node is null, return without adding anything.</li>
   *   <li>Recursively visit the left subtree.</li>
   *   <li>Append the current node to the result list.</li>
   *   <li>Recursively visit the right subtree.</li>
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
    treeNodeList.add(node);
    traverse(node.right,treeNodeList);

  }

}
