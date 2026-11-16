public class OOPLinkedList {
    private OOPLinkedListElement hd;

    public int getHead () {
        return hd.head;
    }

    public void addHead(int h) {
        OOPLinkedListElement newList = new OOPLinkedListElement();
        newList.head = h;
        newList.tail = hd;
        hd = newList;
    }

    public void removeHead() {
        hd = hd.tail;
    }
}

