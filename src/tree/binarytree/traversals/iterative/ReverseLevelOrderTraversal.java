package tree.binarytree.traversals.iterative;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;
import tree.commons.TreeBuilder;
import tree.commons.TreeNode;

/**
 * Visits a binary tree from its deepest level up to the root, preserving
 * left-to-right order within each level.
 *
 * <p>{@link #traverse(TreeNode)} returns a flat list of nodes using a queue and
 * a stack of individual nodes. {@link #traverseLevelByLevel(TreeNode)} prints
 * the levels using a stack of queues, one queue per level.
 *
 * <h2>Example used in main</h2>
 * The array
 * {@code [10, 20, 30, 40, 50, null, 60, null, null, 70, 80, 90, null, null, 100]}
 * builds this tree; {@code null} entries represent missing children:
 * <pre>{@code
 *            10
 *           /  \
 *         20    30
 *        /  \     \
 *       40  50     60
 *          /  \   /
 *         70  80 90
 *           \
 *           100
 * }</pre>
 * <p>The main method prints the values on one line, with a space after each:
 * <pre>{@code
 * 100 70 80 90 40 50 60 20 30 10
 * }</pre>
 */
public class ReverseLevelOrderTraversal {

  /**
   * Builds the illustrated sample tree and prints its reverse level-order list.
   *
   * @param args command-line arguments (unused)
   */
  public static void main(String[] args) {
    Integer [] a = new Integer[]{10,20,30,40,50,null,60,null, null, 70,80,90,null,null,100};
    TreeNode root = TreeBuilder.buildTree(a);
    ReverseLevelOrderTraversal traversal = new ReverseLevelOrderTraversal();
    List<TreeNode> l = traversal.traverse(root);
    l.stream().map(e -> e.val).forEach(c -> System.out.print(c+" "));
  }

  /**
   * Returns existing nodes from the deepest level upward, left to right within
   * each level.
   *
   * <h4>Algorithm</h4>
   * <ol>
   *   <li>Enqueue the non-null root.</li>
   *   <li>Remove a queued node, enqueue its non-null right child before its
   *       left child, and push the node onto the stack.</li>
   *   <li>After the queue is empty, pop every stacked node into the result.</li>
   * </ol>
   * <p>Right-first enqueueing visits each level from right to left. Popping
   * reverses both the level order and the order within each level, producing
   * bottom-up levels with left-to-right values. For the example, push order is
   * {@code [10, 30, 20, 60, 50, 40, 90, 80, 70, 100]}; pop order is
   * {@code [100, 70, 80, 90, 40, 50, 60, 20, 30, 10]}.
   *
   * <p>The explicit {@code pop()} calls provide LIFO order. Iterating or
   * streaming a {@link Stack} visits its elements from bottom to top instead.
   * The input tree is not modified; the result contains original node references.
   *
   * <p>Time is O(n) for n nodes. The queue uses O(w) space for maximum level
   * width w, and the stack uses O(n) auxiliary space. The result uses O(n) space.
   *
   * @param root tree root; may be {@code null}
   * @return a new mutable list in reverse level order, or an empty list for
   *     a null root
   */
  public List<TreeNode> traverse(TreeNode root) {
    Queue<TreeNode> queue = new LinkedList<>();
    Stack<TreeNode> stack = new Stack<>();
    if(root!=null) {
      queue.add(root);
    }
    while (!queue.isEmpty()){
      TreeNode current = queue.remove();
      if(current.right != null) {
        queue.add(current.right);
      }
      if(current.left != null) {
        queue.add(current.left);
      }
      stack.push(current);
    }
    List<TreeNode> list = new ArrayList<>();
    while (!stack.isEmpty()) {
      list.add(stack.pop());
    }
    return list;
  }

  /**
   * Prints levels from deepest to shallowest, preserving left-to-right order
   * within each level.
   *
   * <h4>Algorithm</h4>
   * <ol>
   *   <li>Push a queue containing the non-null root onto the stack.</li>
   *   <li>Read the top queue without removing its nodes and collect their
   *       children, left before right, into a new queue.</li>
   *   <li>Push that next-level queue and repeat until the top queue is empty.</li>
   *   <li>Pop the queues, printing each queue's values followed by a newline.</li>
   * </ol>
   * <p>The stack reverses whole levels; iterating each queue preserves the
   * left-to-right order already stored within it. The input tree is not modified.
   *
   * <p><strong>Current output behavior:</strong> the empty queue pushed after
   * the deepest level is popped first, so output begins with a blank line.
   * A null root prints one blank line. Each printed value has a trailing space.
   * For the illustrated tree, the nonempty lines are:
   * <pre>{@code
   * 100
   * 70 80 90
   * 40 50 60
   * 20 30
   * 10
   * }</pre>
   * <p>Time is O(n) for n nodes. Keeping all level queues on the stack uses
   * O(n) auxiliary space in total.
   *
   * @param root tree root; {@code null} prints one blank line
   */
  public void traverseLevelByLevel(TreeNode root) {
    Stack<Queue<TreeNode>> stack = new Stack<>();
    Queue<TreeNode> queue = new LinkedList<>();
    if(root != null){
      queue.add(root);
    }
    stack.push(queue);
    while (true){
      Queue<TreeNode> currentQ = stack.peek();
      if(currentQ.isEmpty()) {
        break;
      }
      Queue<TreeNode> newQ = new LinkedList<>();
      for(TreeNode n : currentQ) {
        if(n.left != null) {
          newQ.add(n.left);
        }
        if(n.right != null) {
          newQ.add(n.right);
        }
      }
      stack.push(newQ);
    }
    while (!stack.isEmpty()) {
      Queue<TreeNode> q = stack.pop();
      for(TreeNode n : q){
        System.out.print(n.val+" ");
      }
      System.out.println();
    }
  }

}
