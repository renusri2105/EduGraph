package datastructures;

class BTreeNode {

    int t;
    int n;
    int[] keys;
    BTreeNode[] children;
    boolean leaf;

    public BTreeNode(int t, boolean leaf) {

        this.t = t;
        this.leaf = leaf;

        keys = new int[2 * t - 1];

        children = new BTreeNode[2 * t];

        n = 0;
    }

    // Traverse
    public void traverse() {

        int i;

        for (i = 0; i < n; i++) {

            if (!leaf)
                children[i].traverse();

            System.out.print(keys[i] + " ");
        }

        if (!leaf)
            children[i].traverse();
    }
}

public class BTree {

    BTreeNode root;
    int t;

    public BTree(int t) {

        this.t = t;

        root = null;
    }

    // Traverse Tree
    public void traverse() {

        if (root != null)
            root.traverse();
    }
}