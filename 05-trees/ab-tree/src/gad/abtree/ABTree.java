package gad.abtree;

public class ABTree {

    private final int a;
    private final int b;

    private ABTreeInnerNode root;

    public ABTree(int a, int b) {
        this.a = a;
        this.b = b;
    }

    public ABTreeInnerNode getRoot() {
        return root;
    }

    public void setRoot(ABTreeInnerNode root) {
        this.root = root;
    }

    public void insert(int keyToInsert) {
        // TODO
        if (root == null) {
            root = new ABTreeInnerNode(keyToInsert, a, b);
            return;
        }
        root.insert(keyToInsert);
    }

    public int height() {
        // TODO
        if (root == null) return 0;

        return root.height();
    }

    public boolean find(int keyToFind) {
        // TODO
        if (root == null) return false;
        return root.find(keyToFind);
    }

    public boolean validAB() {
        // TODO
        if (root == null) return true;
        return root.validAB(true);
    }



    /**
     * Diese Methode wandelt den Baum in das Graphviz-Format um.
     *
     * @return der Baum im Graphiz-Format
     */
    private String dot() {
        StringBuilder sb = new StringBuilder();
        sb.append("digraph {").append(System.lineSeparator());
        sb.append("\tnode [shape=record];").append(System.lineSeparator());
        if (root != null) {
            root.dot(sb, 0);
        }
        sb.append("}");
        return sb.toString();
    }

    @Override
    public String toString() {
        return dot();
    }

    public boolean remove(int keyToRemove) {
        if (root == null) return false;

        boolean removed = root.remove(keyToRemove);

        if (removed) {
            // Prüfe ob die Wurzel leer ist
            if (root.getKeys().isEmpty()) {
                // Fall 1: Wurzel hat genau ein Kind → wird zur neuen Wurzel (nur wenn es ein InnerNode ist)
                if (root.getChildren().size() == 1 && root.getChildren().get(0) instanceof ABTreeInnerNode) {
                    root = (ABTreeInnerNode) root.getChildren().get(0);
                }
                // Fall 2: Wurzel hat keine Kinder oder nur Blätter → Baum ist leer
                else if (root.getChildren().isEmpty() ||
                        root.getChildren().stream().allMatch(child -> child instanceof ABTreeLeaf)) {
                    root = null;
                }
            }
        }

        return removed;
    }


    public static void main(String[] args){
        ABTree tree = new ABTree(2,4);
        //insert
        tree.insert(109);
        tree.insert(23);
        tree.insert(49);
        tree.insert(180);
        tree.insert(120);
        tree.insert(163);
        tree.insert(172);
        tree.insert(130);
        tree.insert(95);
        tree.insert(156);
        tree.insert(99);
        tree.insert(39);
        tree.insert(178);
        tree.insert(197);
        tree.insert(71);
        tree.insert(194);
        tree.insert(118);
        tree.insert(88);
        //remove
        tree.remove(95);
        System.out.println(tree.dot());
//        tree.remove(194);
//        System.out.println(tree.dot());
//        tree.remove(23);
//        System.out.println(tree.dot());
//        tree.remove(118);
//        System.out.println(tree.dot());
//        tree.remove(109);
//        System.out.println(tree.dot());
//        tree.remove(178);
//        System.out.println(tree.dot());
//        tree.remove(71);
//        System.out.println(tree.dot());
//        tree.remove(88);
//        System.out.println(tree.dot());
//        tree.remove(197);
//        System.out.println(tree.dot());
//        tree.remove(156);
//        System.out.println(tree.dot());
//        tree.remove(99);
//        System.out.println(tree.dot());
//        tree.remove(163);
//        System.out.println(tree.dot());
//        tree.remove(49);
//        System.out.println(tree.dot());
//        tree.remove(172);
//        System.out.println(tree.dot());
//        tree.remove(120);
//        System.out.println(tree.dot());
//        tree.remove(130);
//        System.out.println(tree.dot());
//        tree.remove(180);
//        System.out.println(tree.dot());
//        tree.remove(39);
//        System.out.println(tree.dot());
    }
}
