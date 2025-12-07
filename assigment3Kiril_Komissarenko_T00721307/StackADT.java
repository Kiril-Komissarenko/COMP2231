public interface StackADT<T>{
    public void push(T element);

    public T peek();

    public T pop();

    public int size();

    public boolean isEmpty();

    public String toString();
}
