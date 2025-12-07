package assigment2;

public interface DequeADT<T> {

    public void addFront(T element);

    public void addRear(T element);

    public T removeFront();

    public T removeRear();

    public T first();

    public T last();

    public boolean isEmpty();

    public int size();

    public String toString();
}
