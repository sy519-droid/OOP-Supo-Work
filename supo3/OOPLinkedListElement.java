public class OOPLinkedListElement<T> {
    public T head;                       // the value stored in this node
    public OOPLinkedListElement<T> tail;      // the next node, or null if this is the last

    OOPLinkedListElement(T head, OOPLinkedListElement<T> tail) {
        this.head = head;
        this.tail = tail;
    }
}