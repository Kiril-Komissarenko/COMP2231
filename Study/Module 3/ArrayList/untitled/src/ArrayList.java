import java.util.*;
public abstract class ArrayList<T> implements ListADT<T>, Iterable<T>{
    private final static int DEFAULT_CAPACITY = 100;
    private final static int NOT_FOUND = -1;

    protected int rear;
    protected T[] list;
    protected int modCount;

    public ArrayList()
    {
        list = (T[])(new Object[DEFAULT_CAPACITY]);
    }

    public ArrayList(int initialCapacity)
    {
        rear = 0;
        list = (T[])(new Object[initialCapacity]);
        modCount = 0;
    }
    public T removeFirst()
    {
        if(size() == 0)
            throw new IllegalArgumentException();

        T result = list[0];

        for(int scan = 0; scan < rear - 1; scan++){
            list[scan] = list[scan + 1];
        }

        rear--;
        list[rear] = null;
        modCount++;

        return result;
    }
    public T removeLast()
    {
        if(size() == 0)
            throw new IllegalArgumentException();

        rear--;
        T result = list[rear];
        list[rear] = null;
        modCount++;

        return result;
    }
    public T remove(T element) throws ElementNotFoundException
    {
        T result;
        int index = find(element);

        if (index == NOT_FOUND)
            throw new ElementNotFoundException("ArrayList");

        result = list[index];
        rear--;

        // shift the appropriate elements
        for (int scan=index; scan < rear; scan++)
            list[scan] = list[scan+1];
        list[rear] = null;
        modCount++;
        return result;
    }
    public T first()
    {
        return list[0];
    }
    public T last()
    {
        return list[rear -1];
    }
    /**
     * Returns true if this list contains the specified element.
     *
     * @param target the target element
     * @return true if the target is in the list, false otherwise
     */
    public boolean contains(T target)
    {
        return (find(target) != NOT_FOUND);
    }
    /**
     * Returns the array index of the specified element, or the
     * constant NOT_FOUND if it is not found.
     *
     * @param target the target element
     * @return the index of the target element, or the
     * NOT_FOUND constant
     */
    private int find(T target)
    {
        int scan = 0;
        int result = NOT_FOUND;
        if (!isEmpty())
            while (result == NOT_FOUND && scan < rear)
                if (target.equals(list[scan]))
                    result = scan;
                else
                    scan++;
        return result;
    }
    /**
     * Adds the specified Comparable element to this list, keeping
     * the elements in sorted order.
     *
     * @param element the element to be added to the list
     */
    public void add(T element) throws NonComparableElementException
    {
        if (!(element instanceof Comparable))
            throw new NonComparableElementException("OrderedList");
        Comparable<T> comparableElement = (Comparable<T>)element;
        if (size() == list.length)
            expandCapacity();
        int scan = 0;
// find the insertion location
        while (scan < rear && comparableElement.compareTo(list[scan]) > 0)
            scan++;
// shift existing elements up one
        for (int shift=rear; shift > scan; shift--)
            list[shift] = list[shift-1];
// insert element
        list[scan] = element;
        rear++;
        modCount++;
    }
    /**
     * Adds the specified element after the specified target element.
     * Throws an ElementNotFoundException if the target is not found.
     *
     * @param element the element to be added after the target element
     * @param target the target that the element is to be added after
     */
    public void addAfter(T element, T target) throws ElementNotFoundException
    {
        if (size() == list.length)
            expandCapacity();
        int scan = 0;
// find the insertion point
        while (scan < rear && !target.equals(list[scan]))
            scan++;
        if (scan == rear)
            throw new ElementNotFoundException("UnorderedList");
        scan++;
// shift elements up one
        for (int shift=rear; shift > scan; shift--)
            list[shift] = list[shift-1];
// insert element
        list[scan] = element;
        rear++;
        modCount++;
    }

    public void addToRear(T element)
    {
        if(list.length <= size()){
            expandCapacity();
        }

        list[rear] = element;
        rear++;
        modCount++;
    }
    public void addToFront(T element)
    {
        if(list.length <= size()){
            expandCapacity();
        }

        for(int i = rear; i > 0; i++){
            list[i] = list[i - 1];
        }
        list[0] = element;
        rear++;
        modCount++;
    }
    public boolean isEmpty(){
        return size() == 0;
    }
    public int size()
    {
        return rear;
    }

    public void expandCapacity(){
        T[] newList = (T[])(new Object[list.length * 2]);
        for(int i = 0; i < list.length; i++){
            newList[i] = list[i];
        }
        list = newList;
    }

}
