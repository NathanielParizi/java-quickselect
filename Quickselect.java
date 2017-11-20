import java.util.concurrent.ThreadLocalRandom;

public class Quickselect {
    public static int kthSmallest(int[] values, int k) {
        checkRank(values, k);
        return select(values, k - 1);
    }

    public static int kthLargest(int[] values, int k) {
        checkRank(values, k);
        return select(values, values.length - k);
    }

    private static void checkRank(int[] values, int k) {
        if (k < 1 || k > values.length) {
            throw new IllegalArgumentException("Rank must be between 1 and the array length");
        }
    }

    private static int select(int[] values, int target) {
        int left = 0;
        int right = values.length; // Exclusive.
        while (true) {
            int pivot = values[ThreadLocalRandom.current().nextInt(left, right)];
            int less = left;
            int scan = left;
            int greater = right;
            while (scan < greater) {
                if (values[scan] < pivot) {
                    swap(values, less++, scan++);
                } else if (values[scan] > pivot) {
                    swap(values, scan, --greater);
                    // The value brought in from the right still needs inspection.
                } else {
                    scan++;
                }
            }
            if (target < less) {
                right = less;
            } else if (target >= greater) {
                left = greater;
            } else {
                return pivot;
            }
        }
    }

    private static void swap(int[] values, int i, int j) {
        int temp = values[i];
        values[i] = values[j];
        values[j] = temp;
    }

    public static void main(String[] args) {
        int[] values = {7, 2, 5, 2, 9, 4};
        System.out.println(kthSmallest(values, 2));
        System.out.println(kthLargest(values, 2));
    }
}
