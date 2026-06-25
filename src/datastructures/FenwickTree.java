package datastructures;

public class FenwickTree {

    int[] BIT;
    int n;

    public FenwickTree(int size) {

        n = size;

        BIT = new int[n + 1];
    }

    // Update
    public void update(int index, int value) {

        while (index <= n) {

            BIT[index] += value;

            index += index & (-index);
        }
    }

    // Query
    public int query(int index) {

        int sum = 0;

        while (index > 0) {

            sum += BIT[index];

            index -= index & (-index);
        }

        return sum;
    }

    // Range Query
    public int rangeQuery(int left, int right) {

        return query(right) - query(left - 1);
    }
}