public class OOPLinkedList<T> implements OOPList<T> {
    private OOPLinkedListElement<T> hd;
    private int length;

    public T getHead() {
        if (hd == null) {
            throw new IllegalStateException("List is empty");
        }
        return hd.head;
    }

    public void addHead(T h) {
        hd = new OOPLinkedListElement<>(h, hd);
        length += 1;
    }

    public void removeHead() {
        if (hd == null) {
            throw new IllegalStateException("List is empty");
        }
        hd = hd.tail;
        length -= 1;
    }

    public int getLength() {
        return length;
    }
}