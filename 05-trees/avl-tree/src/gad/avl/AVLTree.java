package gad.avl;

import java.util.HashSet;
import java.util.Set;

public class AVLTree {
    private AVLTreeNode root = null;

    public AVLTree() {
    }

    public AVLTreeNode getRoot() {
        return root;
    }

    public void setRoot(AVLTreeNode root) {
        this.root = root;
    }

    public int height() {
        return root == null ? 0 : root.height();
    }

    public boolean validAVL() {
        Set<AVLTreeNode> visited = new HashSet<>();
        if (hasCycle(root, visited)) {
            return false;
        }
        return checkAVL(root, Integer.MIN_VALUE, Integer.MAX_VALUE) != -1;
    }

    private boolean hasCycle(AVLTreeNode node, Set<AVLTreeNode> visited) {
        if (node == null) {
            return false;
        }
        if (visited.contains(node)) {
            return true;
        }
        visited.add(node);
        return hasCycle(node.getLeft(), visited) || hasCycle(node.getRight(), visited);
    }

    private int checkAVL(AVLTreeNode node, int min, int max) {
        if (node == null) {
            return 0;
        }
        int key = node.getKey();
        if (key < min || key > max) {
            return -1;
        }
        int leftHeight = checkAVL(node.getLeft(), min, key);
        if (leftHeight == -1) {
            return -1;
        }
        int rightHeight = checkAVL(node.getRight(), key, max);
        if (rightHeight == -1) {
            return -1;
        }
        int expectedBalance = rightHeight - leftHeight;
        if (node.getBalance() != expectedBalance) {
            return -1;
        }
        if (Math.abs(expectedBalance) > 1) {
            return -1;
        }
        return 1 + Math.max(leftHeight, rightHeight);
    }

    public void insert(int key) {
        root = insertHelper(root, key);
    }

    private AVLTreeNode insertHelper(AVLTreeNode node, int key) {
        if (node == null) {
            return new AVLTreeNode(key);
        } else if (key < node.getKey()) {
            node.setLeft(insertHelper(node.getLeft(), key));
        } else {
            node.setRight(insertHelper(node.getRight(), key));
        }

        node.update();
        return rebalance(node);
    }

    private AVLTreeNode rebalance(AVLTreeNode node) {
        if (node.getBalance() < -1) {
            if (node.getLeft().getBalance() > 0) {
                node.setLeft(rotateLeft(node.getLeft()));
            }
            return rotateRight(node);
        }

        if (node.getBalance() > 1) {
            if (node.getRight().getBalance() < 0) {
                node.setRight(rotateRight(node.getRight()));
            }
            return rotateLeft(node);
        }

        return node;
    }

    private AVLTreeNode rotateRight(AVLTreeNode a) {
        AVLTreeNode b = a.getLeft();
        a.setLeft(b.getRight());
        b.setRight(a);
        a.update();
        b.update();

        return b;
    }

    private AVLTreeNode rotateLeft(AVLTreeNode a) {
        AVLTreeNode b = a.getRight();
        a.setRight(b.getLeft());
        b.setLeft(a);
        a.update();
        b.update();

        return b;
    }

    public boolean find(int key) {
        return findHelper(root, key);
    }

    private boolean findHelper(AVLTreeNode node, int key) {
        if (node == null) {
            return false;
        }
        if (node.getKey() == key) {
            return true;
        }
        if (key < node.getKey()) {
            return findHelper(node.getLeft(), key);
        }
        return findHelper(node.getRight(), key);
    }


    /**
     * Diese Methode wandelt den Baum in das Graphviz-Format um.
     *
     * @return der Baum im Graphiz-Format
     */
    private String dot() {
        StringBuilder sb = new StringBuilder();
        sb.append("digraph {" + System.lineSeparator());
        if (root != null) {
            root.dot(sb);
        }
        sb.append("}");
        return sb.toString();
    }

    @Override
    public String toString() {
        return dot();
    }

    public static void main(String[] args){
       AVLTreeNode eins = new AVLTreeNode(1);
       AVLTreeNode zwei = new AVLTreeNode(2);
       AVLTreeNode drei = new AVLTreeNode(3);
       zwei.setLeft(eins);
       zwei.setRight(drei);
       AVLTree tree = new AVLTree();
       tree.setRoot(zwei);
        System.out.println(tree.height()); //2
        tree.insert(5);
        System.out.println(tree);
        System.out.println(tree.height()); // 3

    }
}
