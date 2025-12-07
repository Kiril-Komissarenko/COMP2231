package assigment2;

public class Deque<T> implements DequeADT<T> {
    private int count;
    private LinearNode<T> top,bottom;
    /**
     * Creates an empty deque.
     */
    public Deque(){
        top = null;
        bottom = null;
        count = 0;
    }

    /**
     * Adds the specified element to the front of this deque.
     * @param element generic element to be pushed onto deque
     */
    public void addFront(T element) {
        LinearNode<T> temp= new LinearNode<>(element);
        if(count == 0)
            bottom = top = temp;
        else{
            temp.setNext(top);
            top.setPrevious(temp);
            top = temp;
        }
        count++;
    }

    /**
     * Adds the specified element to the rear of this deque.
     * @param element generic element to be pushed onto deque
     */
    public void addRear(T element) {
        LinearNode<T> temp= new LinearNode<>(element);
        if(count == 0)
            bottom = top = temp;
        else{
            bottom.setNext(temp);
            temp.setPrevious(bottom);
            bottom = temp;
        }
        count++;
    }

    /**
     * Removes the element at the front of this deque and returns a
     * reference to it.
     *
     * @return element removed from top of deque
     * @throws EmptyCollectionException if deque is empty
     */
    public T removeFront() throws EmptyCollectionException {
        if(isEmpty()){
            throw new EmptyCollectionException("deque");
        }

        T result = top.getElement();
        top = top.getNext();
        if(top != null){
            top.setPrevious(null);
        }
        else{
            bottom = null;
        }
        count--;
        return result;
    }

    /**
     * Removes the element at the rear of this deque and returns a
     * reference to it.
     *
     * @return element removed from rear of deque
     * @throws EmptyCollectionException if deque is empty
     */
    public T removeRear() throws EmptyCollectionException {
        if(isEmpty()){
            throw new EmptyCollectionException("deque");
        }

        T result = bottom.getElement();
        bottom = bottom.getPrevious();
        if(bottom != null){
            bottom.setNext(null);
        }
        else{
            top = null;
        }
        count--;
        return result;
    }

    /**
     * Returns a reference to the element at the front of this deque.
     * The element is not removed from the deque.
     *
     * @return element on top of deque
     * @throws EmptyCollectionException if deque is empty
     */
    public T first() throws EmptyCollectionException {
        if(isEmpty()){
            throw new EmptyCollectionException("deque");
        }
        return top.getElement();
    }

    /**
     * Returns a reference to the element at the rear of this deque.
     * The element is not removed from the deque.
     *
     * @return element on rear of deque
     * @throws EmptyCollectionException if deque is empty
     */
    public T last() throws EmptyCollectionException {
        if(isEmpty()){
            throw new EmptyCollectionException("deque");
        }
        return bottom.getElement();
    }

    /**
     * Returns true if deque is empty and false if not
     * @return true is deque have no elements
     */
    public boolean isEmpty(){
        return count == 0;
    }

    /**
     * Returns size of deque
     * @return return overall amount of elements in deque as int
     */
    public int size(){
        return count;
    }

    /**
     * Returns deque as String
     * @return return all deque elements together as String
     */
    public  String toString() {
        String result = "";
        LinearNode<T> temp = new LinearNode<>();
        temp = top;
        while(temp != null){
            result += temp.getElement() + " ";
            temp = temp.getNext();
        }
        return result;
    }
}
