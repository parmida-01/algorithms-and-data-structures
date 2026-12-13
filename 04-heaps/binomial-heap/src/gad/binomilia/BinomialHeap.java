package gad.binomilia;

import java.util.*;

public class BinomialHeap {
    BinomialTreeNode[] root;

    public BinomialHeap() {
        root = new BinomialTreeNode[0];
    }

    public int min() {
        if (root == null || root.length == 0) throw new NoSuchElementException();
        int min = root[0].min();
        for (int i = 1; i < root.length; i++) {
            if (root[i].min() < min) {
                min = root[i].min();
            }
        }
        return min;
    }

    public void insert(int key, Result result) {
        //start result
        result.startInsert(key, root);
        //making the node
        BinomialTreeNode newNode = new BinomialTreeNode(key);
        this.root = mergeTree(new BinomialTreeNode[]{newNode}, this.root, result);
    }
/*
    private BinomialTreeNode[] mergeTree(BinomialTreeNode[] nodes, BinomialTreeNode[] root, Result result) {
        ArrayList<BinomialTreeNode> resultHeap = new ArrayList<>();
        BinomialTreeNode carry = null;

        int maxLength = Math.max(nodes != null ? nodes.length : 0, root != null ? root.length : 0);
        int i = 0;

        while (i < maxLength || carry != null) {
            BinomialTreeNode t1 = i < (nodes == null ? 0 : nodes.length) ? nodes[i] : null;
            BinomialTreeNode t2 = i < (root == null ? 0 : root.length) ? root[i] : null;

            int count = 0;
            if (t1 != null) count++;
            if (t2 != null) count++;
            if (carry != null) count++;


            switch (count) {
                case 0:
                    resultHeap.add(null);
                    break;
                case 1:
                    resultHeap.add(t1 != null ? t1 : t2 != null ? t2 : carry);
                    carry = null;
                    break;
                case 2:
                    if (t1 == null) {
                        result.logMerge(t2, carry);
                        carry = BinomialTreeNode.merge(t2, carry);
                        result.logMergedTree(carry);
                    } else if (t2 == null) {
                        result.logMerge(t1, carry);
                        carry = BinomialTreeNode.merge(t1, carry);
                        result.logMergedTree(carry);
                    } else {
                        result.logMerge(t1, t2);
                        carry = BinomialTreeNode.merge(t1, t2);
                        result.logMergedTree(carry);
                    }
                    resultHeap.add(null);
                    break;
                case 3:
                    resultHeap.add(carry);
                    result.logMerge(t1, t2);
                    carry = BinomialTreeNode.merge(t1, t2);
                    result.logMergedTree(carry);
                    break;
            }

            i++;

        }

        while (!resultHeap.isEmpty() && resultHeap.get(resultHeap.size() - 1) == null) {
            resultHeap.remove(resultHeap.size() - 1);
        }

        return resultHeap.toArray(BinomialTreeNode[]::new);
    }

 */

    private BinomialTreeNode[] mergeTree(BinomialTreeNode[] nodes, BinomialTreeNode[] root, Result result) {
        ArrayList<BinomialTreeNode> resultHeap = new ArrayList<>();
        BinomialTreeNode carry = null;

        // Kombiniere alle Bäume in eine Map<Rank, BinomialTreeNode>
        Map<Integer, BinomialTreeNode> rankMap = new HashMap<>();

        if (nodes != null) {
            for (BinomialTreeNode n : nodes) {
                if (n != null) {
                    int r = n.rank();
                    while (rankMap.containsKey(r)) {
                        BinomialTreeNode existing = rankMap.remove(r);
                        result.logMerge(n, existing);
                        n = BinomialTreeNode.merge(n, existing);
                        result.logMergedTree(n);
                        r = n.rank();
                    }
                    rankMap.put(r, n);
                }
            }
        }

        if (root != null) {
            for (BinomialTreeNode r : root) {
                if (r != null) {
                    int rank = r.rank();
                    while (rankMap.containsKey(rank)) {
                        BinomialTreeNode existing = rankMap.remove(rank);
                        result.logMerge(r, existing);
                        r = BinomialTreeNode.merge(r, existing);
                        result.logMergedTree(r);
                        rank = r.rank();
                    }
                    rankMap.put(rank, r);
                }
            }
        }

        // Falls ein carry übrig bleibt (unwahrscheinlich hier, aber zur Sicherheit):
        if (carry != null) {
            int rank = carry.rank();
            while (rankMap.containsKey(rank)) {
                BinomialTreeNode existing = rankMap.remove(rank);
                result.logMerge(carry, existing);
                carry = BinomialTreeNode.merge(carry, existing);
                result.logMergedTree(carry);
                rank = carry.rank();
            }
            rankMap.put(rank, carry);
        }

        resultHeap.addAll(rankMap.values());
        return resultHeap.toArray(BinomialTreeNode[]::new);
    }


    public int deleteMin(Result result) {
        if (root == null || root.length == 0) throw new NoSuchElementException();

        result.startDeleteMin(root);
        int min = min();

        int i = 0;
        for(; i < root.length; i++){
            if(root[i]!= null && root[i].min() == min){
                break;
            }
        }

        BinomialTreeNode minTree = root[i];

        BinomialTreeNode[] remainingHeap = new BinomialTreeNode[root.length - 1];
        System.arraycopy(root, 0, remainingHeap, 0, i);
        System.arraycopy(root, i + 1, remainingHeap, i, root.length - i - 1);

        BinomialTreeNode[] children = minTree.getChildren();
        BinomialTreeNode[] reversedChildren = new BinomialTreeNode[children.length];
        for(int j = 0; j < children.length; j++){
            reversedChildren[j] = children[children.length - j - 1];
        }

        root = mergeTree(remainingHeap, reversedChildren, result);

        return min;
    }

    public static String dot(BinomialTreeNode[] trees) {
        return dot(Arrays.stream(trees).toList());
    }

    public static String dot(Collection<BinomialTreeNode> trees) {
        StringBuilder sb = new StringBuilder();
        sb.append("digraph {").append(System.lineSeparator());
        int id = 0;
        List<Integer> roots = new ArrayList<>();
        for (BinomialTreeNode tree : trees) {
            sb.append(String.format("\tsubgraph cluster_%d {%n", id));
            roots.add(id);
            id = tree.dotNode(sb, id);
            sb.append(String.format("\t}%n"));
        }
        for (int i = 0; i < roots.size() - 1; i++) {
            sb.append(String.format("\t%d -> %d [constraint=false,style=dashed];%n", roots.get(i), roots.get(i + 1)));
        }
        sb.append("}");
        return sb.toString();
    }

    public static void main(String[] args) {
        BinomialHeap binomialHeap = new BinomialHeap();
        Result result = new StudentResult();
        binomialHeap.insert(1, result);
        dot(binomialHeap.root);
        System.out.println(dot(binomialHeap.root));

    }
}
