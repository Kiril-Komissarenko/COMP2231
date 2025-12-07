import java.util.LinkedList;
public class QueueLinkedList<T> implements QueueADT<T>{
    LinkedList<T> list;
    int count;

    public QueueLinkedList(){
        list = new LinkedList<>();
        count = 0;
    }

    /**
     * Adds element to the queue
     */
    public void enqueue(T element){
        list.addLast(element);
        count++;
    }

    /**
     * Remove an element from the beginning of queue
     * @throws IllegalStateException
     */
    public T dequeue() throws IllegalStateException{
        if(isEmpty())
            throw new IllegalStateException();

        count--;
        return list.removeFirst();
    }

    /**
     * Returns first element of queue
     * @throws IllegalStateException
     */
    public T first() throws IllegalStateException{
        if(isEmpty())
            throw new IllegalStateException();

        return list.getFirst();
    }

    /**
     * Return size of queue
     */
    public int size(){
        return count;
    }

    /**
     * Return true if queue is empty and false if not
     */
    public boolean isEmpty(){
        return count == 0;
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
