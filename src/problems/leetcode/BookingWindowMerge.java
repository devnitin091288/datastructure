package problems.leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

public class BookingWindowMerge {

  public static void main(String[] args) {
    int[][] a = new int[4][2];
    a[0] = new int[]{2,6};
    a[1] = new int[]{1,3};
    a[2] = new int[]{15,18};
    a[3] = new int[]{8,10};
    BookingWindowMerge b = new BookingWindowMerge();
    int[][] c = b.merge(a);

    for (int[] ints : c) {
      System.out.println(ints[0] + " " + ints[1]);
    }
  }

  public int[][] merge(int[][] intervals) {
    Arrays.sort(intervals, (a,b) -> {return a[0]-b[0];});
    int len = intervals.length;
    List<List<Integer>> merged = new ArrayList<>();
    if(len == 0) {
      return convertToArray(merged);
    }
    List<Integer> a = new ArrayList<>();
    a.add(intervals[0][0]);
    a.add(intervals[0][1]);
    merged.add(a);
    int lcounter = 0;
    int acounter = 1;
    while (acounter<len) {
      if(merged.get(lcounter).get(1) >= intervals[acounter][0]) {
        merged.get(lcounter).set(1,Math.max(merged.get(lcounter).get(1),intervals[acounter][1]));
        acounter++;
      }
      else {

        List<Integer> b = new ArrayList<>();
        b.add(intervals[acounter][0]);
        b.add(intervals[acounter][1]);
        merged.add(b);
        acounter++;
        lcounter++;
      }
    }
    return convertToArray(merged);
  }

  private int[][] convertToArray(List<List<Integer>> a) {
    int[][] b = new int[a.size()][2];
    int c = 0;
    for(List<Integer> l : a) {
      int[] d = new int[2];
      d[0]=l.get(0);
      d[1]=l.get(1);
      b[c] = d;
      c++;
    }
    return b;
  }



}
