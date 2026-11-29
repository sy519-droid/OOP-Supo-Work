import java.util.AbstractList;
import java.util.List;

public class CollectionArrayList<E> extends AbstractList<E> {
    private E[] data = (E[]) new Object[10];
    private int size = 0;

    public int size() {
        return size;
    }

    public E get(int index) { // abstract method inside AbstractList 
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException ("Index out of bounds.");
        }
        else {return data[index];}
    }

    @Override
    public void add(int index, E element) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException ("Index out of bounds.");
        }
        if (data.length == size) {
            E[] aux = (E[]) new Object[size * 2];
            for (int i = 0; i < size; i++) {
                aux[i] = data[i];
            }
            data = aux;
        }
        for(int i = size;i > index; i--) {
            data[i] = data[i-1];
        }
        data[index] = element;
        size++;
    }
    

    @Override
    public boolean add(E e) {
        if (data.length == size) {
            E[] aux = (E[]) new Object[size * 2];
            for (int i = 0; i < size; i++) {
                aux[i] = data[i];
            }
            data = aux;
            data[size] = e;
            size++;
            return true;
        }    
        else{
            data[size] = e;
            size++;
            return true;
        }
    }

    @Override
    public E remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException ("Index out of bounds.");
        }
        E removedItem = data[index];
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i+1];
        }
        data[size - 1] = null; // clear the last element
        size--;
        return removedItem;
    }

    @Override
    public E set(int index, E element) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException ("Index out of bounds.");
        }
        E replacedItem = data[index];
        data[index] = element;
        return replacedItem;
    }
}