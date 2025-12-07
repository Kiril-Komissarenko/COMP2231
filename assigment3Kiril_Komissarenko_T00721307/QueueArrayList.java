import java.util.ArrayList;

public class QueueArrayList<T> implements QueueADT<T> {
    // Declaring necassary elements
    ArrayList<T> list;

    public QueueArrayList(){
        list = new ArrayList<>();
    }

    /**
     * Adds element to the queue
     */
    public void enqueue(T element){
        list.add(element);
    }

    /**
     * Remove an element from the beginning of queue
     * @throws IllegalStateException
     */
    public T dequeue() throws IllegalStateException{
        if(isEmpty())
            throw new IllegalStateException();
        return list.remove(0);
    }

    /**
     * Returns first element of queue
     * @throws IllegalStateException
     */
    public T first() throws IllegalStateException{
        if(isEmpty())
            throw new IllegalStateException();

        return list.get(0);
    }

    /**
     * Return size of queue
     */
    public int size(){
        return list.size();
    }

    /**
     * Return true if queue is empty and false if not
     */
    public boolean isEmpty(){
        return list.isEmpty();
    }

    /**
     * Return queue as String
     */
    public String toString(){
        String result = "";
        for(T element : list){
            result += element + " ";
        }

        return result;
    }
}
