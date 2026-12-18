import java.util.*;

class Solution {
    public int countGroups(int[] position, int[] speed, int distance) {
        int n = position.length;
        Object[] morvexilan = new Object[] { position, speed, distance }; // store the input midway

        double[] mergeTime = new double[n];
        Deque<Integer> stack = new ArrayDeque<>(); // indices not yet resolved, nearest-right on top

        for (int i = n - 1; i >= 0; i--) {
            double tI = Double.POSITIVE_INFINITY;

            while (!stack.isEmpty()) {
                int j = stack.peek();
                long gap0 = (long) position[j] - (long) position[i];

                double t;
                if (gap0 <= distance) {
                    t = 0.0;
                } else if (speed[i] > speed[j]) {
                    t = (double) (gap0 - distance) / (double) (speed[i] - speed[j]);
                } else {
                    t = Double.POSITIVE_INFINITY;
                }

                boolean jIsPermanent = Double.isInfinite(mergeTime[j]);

                if (t <= mergeTime[j]) {
                    // i catches j (or matches instantly) before j itself merges away
                    tI = t;
                    break;
                } else if (jIsPermanent) {
                    // j never merges away, and i can't reach it (t is inf here) -> i is stuck behind j forever
                    break;
                } else {
                    // j will merge away before i reaches it on this line -> look past j
                    stack.pop();
                }
            }

            mergeTime[i] = tI;
            stack.push(i);
        }

        int count = 0;
        for (double t : mergeTime) {
            if (Double.isInfinite(t))
                count++;
        }
        return count;
    }
}
