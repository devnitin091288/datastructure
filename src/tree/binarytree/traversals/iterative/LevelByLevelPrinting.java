package tree.binarytree.traversals.iterative;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import tree.commons.TreeBuilder;
import tree.commons.TreeNode;

/**
 * Prints a binary tree from the root downward, with one level per line.
 *
 * <p>Both implementations preserve left-to-right order within each level.
 * {@link #print(TreeNode)} keeps separate lists for the current and next levels;
 * {@link #printWithSingleQueue(TreeNode)} uses a FIFO queue and level sizes.
 *
 * <h2>Example used in main</h2>
 * The array {@code [1, 2, 3, 4, 5, 6, 7, null, null, 8, 9, null, null, 10]}
 * builds this tree; {@code null} entries represent missing children:
 * <pre>{@code
 *           1
 *         /   \
 *        2     3
 *       / \   / \
 *      4   5 6   7
 *         / \   /
 *        8   9 10
 * }</pre>
 * <p>Both methods print these levels (each value is followed by a space):
 * <pre>{@code
 * 1
 * 2 3
 * 4 5 6 7
 * 8 9 10
 * }</pre>
 */
public class LevelByLevelPrinting {

  /**
   * Builds the illustrated sample tree and prints it using separate level lists.
   *
   * @param args command-line arguments (unused)
   */
  public static void main(String[] args) {
    Integer[] a = new Integer[]{1,2,3,4,5,6,7,null,null,8,9,null,null,10};
    TreeNode root = TreeBuilder.buildTree(a);
    LevelByLevelPrinting printing = new LevelByLevelPrinting();
    printing.print(root);
  }

  /**
   * Prints one level per line using a single FIFO queue and explicit counts.
   *
   * <h4>Algorithm</h4>
   * <ol>
   *   <li>Enqueue the non-null root; the first level contains one node.</li>
   *   <li>Remove and print exactly {@code levelSize} nodes.</li>
   *   <li>Enqueue their non-null children, left before right, counting each
   *       child in {@code nextLevelSize}.</li>
   *   <li>Print a newline and use the child count as the next level's size.</li>
   * </ol>
   * <p>The fixed count prevents newly enqueued children from being printed on
   * their parents' line. Each value is followed by a space, and each level ends
   * with a newline. The input tree is not modified.
   *
   * <p>Time is O(n) for n nodes; auxiliary queue space is O(w), where w is
   * the maximum number of nodes at any level.
   *
   * @param node tree root; {@code null} produces no output
   */
  public void printWithSingleQueue(TreeNode node){
    Queue<TreeNode> currentLevel = new LinkedList<>();
    if(node != null) {
      currentLevel.add(node);
    }
    int levelSize = 1;
    while (!currentLevel.isEmpty()) {
      int nextLevelSize = 0;
      for(int i = 0; i<levelSize;i++){
        TreeNode n = currentLevel.remove();
        System.out.print(n.val+" ");
        if(n.left != null){
          currentLevel.add(n.left);
          nextLevelSize++;
        }
        if(n.right != null){
          currentLevel.add(n.right);
          nextLevelSize++;
        }
      }
      levelSize = nextLevelSize;
      System.out.println();
    }

  }

  /**
   * Prints one level per line using separate current-level and next-level lists.
   *
   * <h4>Algorithm</h4>
   * <ol>
   *   <li>Place the non-null root in the current-level list.</li>
   *   <li>Print every node in that list, appending each node's non-null left
   *       child and then right child to a fresh next-level list.</li>
   *   <li>Print a newline, replace the current list with the next list, and
   *       repeat until no nodes remain.</li>
   * </ol>
   * <p>Keeping children in a separate list preserves level boundaries. Each
   * value is followed by a space, and each level ends with a newline.
   * The input tree is not modified.
   *
   * <p>Time is O(n) for n nodes; the two lists together use O(w) auxiliary
   * space, where w is the maximum number of nodes at any level.
   *
   * @param node tree root; {@code null} produces no output
   */
  public void print(TreeNode node){
    List<TreeNode> currentLevel = new ArrayList<>();
    if(node != null) {
      currentLevel.add(node);
    }

    while (!currentLevel.isEmpty()) {
      List<TreeNode> nextLevel = new ArrayList<>();
      for(TreeNode n : currentLevel){
        System.out.print(n.val+" ");
        if(n.left != null){
          nextLevel.add(n.left);
        }
        if(n.right != null){
          nextLevel.add(n.right);
        }
      }
      currentLevel = nextLevel;
      System.out.println();
    }
  }

}
