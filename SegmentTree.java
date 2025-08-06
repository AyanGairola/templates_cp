import java.util.*;


public class SegmentTree {
    class Node {  // may change
        long val;

        Node() { // Identity element
            val = 0; // may change
        }

        Node(long v) {  // Actual Node
            val = v; // may change
        }

        void merge(Node left, Node right) { 
            this.val = left.val ^ right.val; // may change
        }
    }

    class Update {
        long val; // may change

        Update(long v) { // Actual Update
            val = v; // may change
        }

        void apply(Node node) { // apply update to given node
            node.val = val;  // may change
        }
    }

    Node[] tree;
    long[] arr; // type may change
    int n, s;

    SegmentTree(int len, long[] a) { // change if type updated
        arr = Arrays.copyOf(a, len);
        n = len;
        s = 4*n;
        tree = new Node[s];
        for (int i = 0; i < s; i++)
            tree[i] = new Node();
        build(0, n - 1, 1);
    }

    void build(int start, int end, int index) {  // Never change this
        if (start == end) {
            tree[index] = new Node(arr[start]);
            return;
        }
        int mid = (start + end) / 2;
        build(start, mid, 2 * index);
        build(mid + 1, end, 2 * index + 1);
        tree[index] = new Node();
        tree[index].merge(tree[2 * index], tree[2 * index + 1]);
    }

    void update(int start, int end, int index, int queryIndex, Update u) {  // Never Change this
        if (start == end) {
            u.apply(tree[index]);
            return;
        }
        int mid = (start + end) / 2;
        if (queryIndex <= mid)
            update(start, mid, 2 * index, queryIndex, u);
        else
            update(mid + 1, end, 2 * index + 1, queryIndex, u);
        tree[index].merge(tree[2 * index], tree[2 * index + 1]);
    }

    Node query(int start, int end, int index, int left, int right) { // Never change this
        if (start > right || end < left)
            return new Node();
        if (start >= left && end <= right)
            return tree[index];
        int mid = (start + end) / 2;
        Node l = query(start, mid, 2 * index, left, right);
        Node r = query(mid + 1, end, 2 * index + 1, left, right);
        Node ans = new Node();
        ans.merge(l, r);
        return ans;
    }

    void makeUpdate(int idx, long val) { // pass in as many parameters as required
        Update u = new Update(val);  // may change
        update(0, n - 1, 1, idx, u);
    }

    long makeQuery(int l, int r) {
        return query(0, n - 1, 1, l, r).val;
    }
}
