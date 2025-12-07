import java.util.Arrays;

/**
 * ArrayHeap provides an array implementation of a minheap.
 *
 * @author Java Foundations
 * @version 4.0
 */
public class ArrayHeap<T> extends ArrayBinaryTree<T> implements HeapADT<T> {
    /**
     * Creates an empty heap.
     */
    public ArrayHeap() {
        super();
    }

    /**
     * Rewrite heap adding elements from the array in proper order
     */
    public void heapify(T[] initialArray) {
        int size = initialArray.length;
        count = size;

        //Increase size of heap while it's smaller than array size
        while (tree.length < size)
            expandCapacity();

        //Copy an unsorted array to heap
        System.arraycopy(initialArray, 0, tree, 0, size);

        //Iteration thru each parent
        for (int parent = size / 2 - 1; parent >= 0; parent--) {
            int current = parent;

            //Sorting each elements until reached leafs or nothing to change
            while (true) {
                //declaring left and right child
                int left = 2 * current + 1;
                int right = 2 * current + 2;

                //if no left child exit loop
                if (left >= size) break;

                // find smaller child
                int minChild = left;
                if (right < size &&
                        ((Comparable) tree[right]).compareTo(tree[left]) < 0) {
                    minChild = right;
                }

                //if parent smaller than the smallest child exit loop
                if (((Comparable) tree[current]).compareTo(tree[minChild]) <= 0) {
                    break;
                }

                //doing swap if the smallest child smaller then parent
                T tmp = tree[current];
                tree[current] = tree[minChild];
                tree[minChild] = tmp;

                //Changing the position of the current element to iterate until reach leaf or sorted part of heap
                current = minChild;
            }
        }

        modCount++;
    }

    /**
     * Adds the specified element to this heap in the appropriate
     * position according to its key value.
     *
     * @param obj the element to be added to the heap
     */
    public void addElement(T obj) {
        if (count == tree.length)
            expandCapacity();
        tree[count] = obj;
        count++;
        modCount++;
        if (count > 1)
            heapifyAdd();
    }

    /**
     * Reorders this heap to maintain the ordering property after
     * adding a node.
     */
    private void heapifyAdd() {
        T temp;
        int next = count - 1;
        temp = tree[next];
        while ((next != 0) &&
                (((Comparable) temp).compareTo(tree[(next - 1) / 2]) < 0)) {
            tree[next] = tree[(next - 1) / 2];
            next = (next - 1) / 2;
        }
        tree[next] = temp;
    }

    /**
     * Remove the element with the lowest value in this heap and
     * returns a reference to it. Throws an EmptyCollectionException if
     * the heap is empty.
     *
     * @return a reference to the element with the lowest value in this heap
     * @throws EmptyCollectionException if the heap is empty
     */
    public T removeMin() throws EmptyCollectionException {
        if (isEmpty())
            throw new EmptyCollectionException("ArrayHeap");
        T minElement = tree[0];
        tree[0] = tree[count - 1];
        heapifyRemove();
        count--;
        modCount--;
        return minElement;
    }

    /**
     * Reorders this heap to maintain the ordering property
     * after the minimum element has been removed.
     */
    private void heapifyRemove() {
        T temp;
        int node = 0;
        int left = 1;
        int right = 2;
        int next;
        if ((tree[left] == null) && (tree[right] == null))
            next = count;
        else if (tree[right] == null)
            next = left;
        else if (((Comparable) tree[left]).compareTo(tree[right]) < 0)
            next = left;
        else
            next = right;
        temp = tree[node];

        while ((next < count) &&
                (((Comparable) tree[next]).compareTo(temp) < 0)) {
            tree[node] = tree[next];
            node = next;
            left = 2 * node + 1;
            right = 2 * (node + 1);
            if ((tree[left] == null) && (tree[right] == null))
                next = count;
            else if (tree[right] == null)
                next = left;
            else if (((Comparable) tree[left]).compareTo(tree[right]) < 0)
                next = left;
            else
                next = right;
        }
        tree[node] = temp;
    }

    public T findMin(){
        return tree[0];
    }
}