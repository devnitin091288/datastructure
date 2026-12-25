package tree.binarytree.traversals.iterative;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import tree.commons.TreeBuilder;
import tree.commons.TreeNode;

/**
 * Collects binary-tree nodes in breadth-first (level-order) sequence.
 *
 * <p>Despite the class name, this implementation performs BFS, not DFS: a FIFO
 * queue visits all nodes at one depth before visiting the next depth. Children
 * are enqueued left before right, so each level is visited from left to right.
 *
 * <h2>Example used in main</h2>
 * The array {@code [5, 1, 4, null, null, 3, 6]} builds this tree;
 * {@code null} entries represent missing children:
 * <pre>{@code
 *       5
 *      / \
 *     1   4
 *        / \
 *       3   6
 * }</pre>
 * <p>The collected values are {@code [5, 1, 4, 3, 6]}. The main method prints
 * each value on its own line.
 */
public class LevelOrderTraversal {

  /**
   * Builds the illustrated sample tree and prints its breadth-first traversal.
   *
   * @param args command-line arguments (unused)
   */
  public static void main(String[] args) {
    Integer[] a = new Integer[]{5,1,4,null,null,3,6};
    TreeNode root = TreeBuilder.buildTree(a);
    LevelOrderTraversal traversal = new LevelOrderTraversal();
    List<TreeNode> dfsTraversal = traversal.traverse(root);
    dfsTraversal.stream().map(e->e.val).forEach(System.out::println);
  }
  /**
   * Returns existing nodes in level order, from left to right within each level.
   *
   * <h4>Algorithm</h4>
   * <ol>
   *   <li>Enqueue the root if it is non-null.</li>
   *   <li>Remove the oldest queued node and append it to the result.</li>
   *   <li>Enqueue its non-null left child, then its non-null right child.</li>
   *   <li>Repeat until the queue is empty.</li>
   * </ol>
   * <p>The queue contains discovered nodes awaiting a visit, possibly from two
   * adjacent levels. FIFO removal ensures shallower nodes are visited first.
   * The input tree is not modified; the returned list contains the original
   * node references, not copies.
   *
   * <p>Time is O(n) for n nodes. The queue uses O(w) auxiliary space, where w
   * is the maximum number of nodes at any level. The result uses O(n) space.
   *
   * @param root tree root; may be {@code null}
   * @return a new mutable list in breadth-first order, or an empty list for
   *     a null root
   */
  public List<TreeNode> traverse(TreeNode root){
    List<TreeNode> levelOrderTraversal = new ArrayList<>();
    Queue<TreeNode> currentLevel = new LinkedList<>();
    if(root != null){
      currentLevel.add(root);
    }
    while (!currentLevel.isEmpty()) {
      TreeNode node = currentLevel.remove();
      levelOrderTraversal.add(node);
      if(node.left != null) {
        currentLevel.add(node.left);
      }
      if(node.right != null) {
        currentLevel.add(node.right);
      }
    }
    return levelOrderTraversal;
  }
}
