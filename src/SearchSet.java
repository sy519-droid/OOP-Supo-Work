public class SearchSet {
    private int numElements;
    private BinaryTreeNode head;

    public SearchSet() {
        numElements = 0;
        head = null;
    }

    public void insert(int newNode) {
        if (contains(newNode)) {
            System.out.println("Already exists in set, refuse to insert");
            return;
        }
        if (head == null) {
            head = new BinaryTreeNode(newNode);
            numElements += 1;
        }
        else {
            BinaryTreeNode current = head;
            while (current != null) {
                if (newNode < current.getValue()) {
                    if (current.getLeft() == null) {
                        current.setLeft(new BinaryTreeNode(newNode));
                        numElements += 1;
                        break;
                    }
                    current = current.getLeft();
                } else {
                    if (current.getRight() == null) {
                        current.setRight(new BinaryTreeNode(newNode));
                        numElements += 1;
                        break;
                    }
                    current = current.getRight();
                }
            }
        }
    }

    public int getNumElements() {
        return numElements;
    }

    public boolean contains(int node) {
        BinaryTreeNode current = head;
        while (current != null) {
            if (node == current.getValue()) {
                return true;
            } else if (node < current.getValue()) {
                current = current.getLeft();
            } else {
                current = current.getRight();
            }
        }
        return false;
    }
}

public void main (String[] args) {
    SearchSet set = new SearchSet();
    set.insert(9);
    set.insert(5);
    set.insert(12);
    set.insert(1);
    set.insert(5);
    System.out.println(set.getNumElements());
    System.out.println(set.contains(5));
    System.out.println(set.contains(2));
}

