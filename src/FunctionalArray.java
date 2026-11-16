public class FunctionalArray {
    private BinaryTreeNode tree;
    private int size;

    public FunctionalArray (int size) {
        this.size = size;
        int length = size;
        while (size > 0) {
            int position = length - size + 1; // Make the first index 1, so that we can do breadth first ordering.
            if (position == 1) {
                tree = new BinaryTreeNode(0);
            }
            else {
                BinaryTreeNode parent = nodeAt(position / 2 - 1);
                if (position % 2 == 0) {
                    parent.setLeft(new BinaryTreeNode(0));
                }
                else {
                    parent.setRight(new BinaryTreeNode(0));
                }
            }
            size -= 1;
        }
    }

    // Find the node at the given index.
    private BinaryTreeNode nodeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of range for size " + size);
        }
        int i = index + 1;
        BinaryTreeNode current = tree;
        while (i != 1) {
            if (i % 2 == 0) {
                current = current.getLeft();
            } else {
                current = current.getRight();
            }
            i /= 2;
        }
        return current;
    }

    public void set (int index, int value) {
        nodeAt(index).setValue(value);
    }

    public int get (int index) {
        return nodeAt(index).getValue();
    }
}