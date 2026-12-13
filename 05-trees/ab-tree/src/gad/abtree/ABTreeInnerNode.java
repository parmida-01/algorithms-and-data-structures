package gad.abtree;

import java.util.ArrayList;
import java.util.List;

public class ABTreeInnerNode extends ABTreeNode {
    private List<Integer> keys;
    private List<ABTreeNode> children;

    public ABTreeInnerNode(List<Integer> keys, List<ABTreeNode> children, int a, int b) {
        super(a, b);
        this.keys = keys;
        this.children = children;
    }

    public ABTreeInnerNode(int key, ABTreeNode left, ABTreeNode right, int a, int b) {
        super(a, b);
        keys = new ArrayList<>();
        children = new ArrayList<>();
        keys.add(key);
        children.add(left);
        children.add(right);
    }

    public ABTreeInnerNode(int key, int a, int b) {
        this(key, new ABTreeLeaf(a, b), new ABTreeLeaf(a, b), a, b);
    }

    public List<ABTreeNode> getChildren() {
        return children;
    }

    public List<Integer> getKeys() {
        return keys;
    }

    @Override
    public void insert(int keyToInsert) {
        // TODO ?
        SplitResult result = insertRecursive(keyToInsert);
        if (result != null) {
            // Wurzel spaltet sich → neue Wurzel
            keys = new ArrayList<>();
            children = new ArrayList<>();
            keys.add(result.promotedKey);
            children.add(result.leftChild);
            children.add(result.rightChild);
        }
    }

    private SplitResult insertRecursive(int keyToInsert) {
        int i = 0;
        while (i < keys.size() && keyToInsert > keys.get(i)) {
            i++;
        }
        // Duplikate ignorieren
        if (i < keys.size() && keyToInsert == keys.get(i)) {
            return null;
        }

        ABTreeNode child = children.get(i);
        if (child instanceof ABTreeLeaf) {
            // Blatt → neuer Schlüssel kommt in diesen Knoten
            keys.add(i, keyToInsert);
            children.add(i + 1, new ABTreeLeaf(a, b));
        } else if (child instanceof ABTreeInnerNode) {
            SplitResult childResult = ((ABTreeInnerNode) child).insertRecursive(keyToInsert);
            if (childResult != null) {
                keys.add(i, childResult.promotedKey);
                children.set(i, childResult.leftChild);
                children.add(i + 1, childResult.rightChild);
            }
        }

        if (children.size() > b) {
            // Aufspalten nötig
            return split();
        }
        return null;
    }

    private SplitResult split() {
        int midIndex = b / 2;
        int promotedKey = keys.get(midIndex);

        List<Integer> leftKeys = new ArrayList<>(keys.subList(0, midIndex));
        List<ABTreeNode> leftChildren = new ArrayList<>(children.subList(0, midIndex + 1));
        ABTreeInnerNode leftNode = new ABTreeInnerNode(leftKeys, leftChildren, a, b);

        List<Integer> rightKeys = new ArrayList<>(keys.subList(midIndex + 1, keys.size()));
        List<ABTreeNode> rightChildren = new ArrayList<>(children.subList(midIndex + 1, children.size()));
        ABTreeInnerNode rightNode = new ABTreeInnerNode(rightKeys, rightChildren, a, b);

        return new SplitResult(promotedKey, leftNode, rightNode);
    }

    @Override
    public int height() {
        // TODO ?
        return 1 + children.get(0).height();
    }

    @Override
    public boolean find(int keyToFind) {
        // TODO ?
        int i = 0;
        while (i < keys.size() && keyToFind > keys.get(i)) {
            i++;
        }
        if (i < keys.size() && keyToFind == keys.get(i)) {
            return true;
        }

        return children.get(i).find(keyToFind);
    }

    // ABTreeInnerNode.java
    public boolean validAB() {
        // Dummy: falls jemand direkt diese Methode aufruft
        return validAB(false); // standardmäßig nicht die Wurzel
    }


    public boolean validAB(boolean isRoot) {
        // Regel: Alle Schlüssel in gültigen Schranken
        if (!checkKeyBounds(null, null)) return false;

        // Regel: Kinderanzahl je nach Wurzel oder nicht
        int childCount = children.size();
        if (!isRoot && (childCount < a || childCount > b)) return false;
        if (isRoot && (childCount < 2 || childCount > b)) return false;

        // Regel: Alle Teilbäume gleiche Höhe und rekursiv gültig
        int expectedHeight = children.get(0).height();
        for (ABTreeNode child : children) {
            if (child.height() != expectedHeight || !child.validAB()) return false;
        }

        // Prüfe, ob die Schlüssel aufsteigend sortiert sind
        for (int i = 1; i < keys.size(); i++) {
            if (keys.get(i) <= keys.get(i - 1)) {
                return false;
            }
        }


        return true;
    }


    private boolean isSorted(List<Integer> list) {
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i - 1) >= list.get(i)) return false;
        }
        return true;
    }

    @Override
    public boolean checkKeyBounds(Integer min, Integer max) {
        // Prüfe alle Schlüssel im aktuellen Knoten
        for (Integer key : keys) {
            if ((min != null && key <= min) || (max != null && key >= max)) return false;
        }

        // Rekursiv Kinder prüfen
        for (int i = 0; i < children.size(); i++) {
            Integer childMin = (i == 0) ? min : keys.get(i - 1);
            Integer childMax = (i == keys.size()) ? max : keys.get(i);
            if (!children.get(i).checkKeyBounds(childMin, childMax)) return false;
        }

        return true;
    }

    @Override
    protected int dot(StringBuilder sb, int from) {
        int mine = from++;
        sb.append(String.format("\tstruct%s [label=\"", mine));
        for (int i = 0; i < 2 * keys.size() + 1; i++) {
            if (i > 0) {
                sb.append("|");
            }
            sb.append(String.format("<f%d> ", i));
            if ((i & 1) == 1) {
                sb.append(keys.get(i / 2));
            }
        }
        sb.append("\"];").append(System.lineSeparator());
        for (int i = 0; i < children.size(); i++) {
            int field = 2 * i;
            sb.append(String.format("\tstruct%d:<f%d> -> struct%d;%n", mine, field, from));
            from = children.get(i).dot(sb, from);
        }
        return from;
    }


    private static class SplitResult {
        int promotedKey;
        ABTreeNode leftChild;
        ABTreeNode rightChild;

        SplitResult(int promotedKey, ABTreeNode leftChild, ABTreeNode rightChild) {
            this.promotedKey = promotedKey;
            this.leftChild = leftChild;
            this.rightChild = rightChild;
        }
    }

    @Override
    public int min() {
        return children.get(0).min();
    }

    @Override
    public int max() {
        return children.get(children.size() - 1).max();
    }

    @Override
    public boolean remove(int keyToRemove) {
        int i = 0;
        while (i < keys.size() && keyToRemove > keys.get(i)) {
            i++;
        }

        // Schlüssel im aktuellen Knoten gefunden
        if (i < keys.size() && keyToRemove == keys.get(i)) {
            ABTreeNode leftChild = children.get(i);
            ABTreeNode rightChild = children.get(i + 1);

            // Wenn linkes Kind KEIN Blatt → echten Vorgänger suchen
            if (!(leftChild instanceof ABTreeLeaf)) {
                ABTreeNode pred = leftChild;
                while (!(pred instanceof ABTreeLeaf)) {
                    ABTreeInnerNode predInner = (ABTreeInnerNode) pred;
                    pred = predInner.children.get(predInner.children.size() - 1);
                }

                // Schlüssel ganz rechts im letzten inneren Knoten vor dem Blatt
                ABTreeInnerNode predParent = (ABTreeInnerNode) leftChild;
                while (!(predParent.children.get(predParent.children.size() - 1) instanceof ABTreeLeaf)) {
                    predParent = (ABTreeInnerNode) predParent.children.get(predParent.children.size() - 1);
                }
                int predecessor = predParent.keys.get(predParent.keys.size() - 1);

                keys.set(i, predecessor);
                leftChild.remove(predecessor);
            }

            // Wenn rechtes Kind KEIN Blatt → echten Nachfolger suchen
            else if (!(rightChild instanceof ABTreeLeaf)) {
                ABTreeNode succ = rightChild;
                while (!(succ instanceof ABTreeLeaf)) {
                    ABTreeInnerNode succInner = (ABTreeInnerNode) succ;
                    succ = succInner.children.get(0);
                }

                ABTreeInnerNode succParent = (ABTreeInnerNode) rightChild;
                while (!(succParent.children.get(0) instanceof ABTreeLeaf)) {
                    succParent = (ABTreeInnerNode) succParent.children.get(0);
                }
                int successor = succParent.keys.get(0);

                keys.set(i, successor);
                rightChild.remove(successor);
            }

            // Wenn beide Kinder Blätter sind, lösche einfach Schlüssel
            else {
                keys.remove(i);
                children.remove(i + 1);
            }
        }

        // Schlüssel nicht im Knoten, weiter in Teilbaum suchen
        else {
            if (i >= children.size()) return false;
            boolean removed = children.get(i).remove(keyToRemove);
            if (!removed) return false;
        }

        // Nach dem Entfernen: balancieren
        balanceAfterRemove(i);
        return true;
    }


    private void balanceAfterRemove(int index) {
        ABTreeNode child = children.get(index);

        if (child instanceof ABTreeInnerNode) {
            ABTreeInnerNode inner = (ABTreeInnerNode) child;

            if (inner.children.size() < a) {
                // Versuche zu stehlen
                if (index > 0 && children.get(index - 1).canSteal()) {
                    stealFromLeft(index);
                } else if (index + 1 < children.size() && children.get(index + 1).canSteal()) {
                    stealFromRight(index);
                } else {
                    // Merge mit linkem oder rechtem Nachbarn
                    if (index + 1 < children.size()) {
                        mergeWithRight(index);
                    } else {
                        mergeWithLeft(index);
                    }
                }
            }
        }
    }

    private void stealFromLeft(int index) {
        ABTreeInnerNode left = (ABTreeInnerNode) children.get(index - 1);
        ABTreeInnerNode curr = (ABTreeInnerNode) children.get(index);

        int stolenKey = left.keys.remove(left.keys.size() - 1);
        ABTreeNode stolenChild = left.children.remove(left.children.size() - 1);

        curr.keys.add(0, keys.get(index - 1));
        curr.children.add(0, stolenChild);

        keys.set(index - 1, stolenKey);
    }

    private void stealFromRight(int index) {
        ABTreeInnerNode right = (ABTreeInnerNode) children.get(index + 1);
        ABTreeInnerNode curr = (ABTreeInnerNode) children.get(index);

        int stolenKey = right.keys.remove(0);
        ABTreeNode stolenChild = right.children.remove(0);

        curr.keys.add(keys.get(index));
        curr.children.add(stolenChild);

        keys.set(index, stolenKey);
    }

    private void mergeWithRight(int index) {
        ABTreeInnerNode left = (ABTreeInnerNode) children.get(index);
        ABTreeInnerNode right = (ABTreeInnerNode) children.get(index + 1);

        left.keys.add(keys.remove(index));
        left.keys.addAll(right.keys);
        left.children.addAll(right.children);

        children.remove(index + 1);
    }

    private void mergeWithLeft(int index) {
        mergeWithRight(index - 1);
    }

    @Override
    public boolean canSteal() {
        return children.size() > a;
    }

}
