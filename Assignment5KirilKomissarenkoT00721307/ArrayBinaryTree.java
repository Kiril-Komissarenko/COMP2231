/**
 * ArrayBinaryTree implements the BinaryTreeADT interface using an array
 *
 * @author Java Foundations
 * @version 4.0
 */

import java.util.*;

public class ArrayBinaryTree<T> implements BinaryTreeADT<T>, Iterable<T> {
    private static final int DEFAULT_CAPACITY = 50;
    protected int count;
    protected T[] tree;
    protected int modCount;

    /**
     * Creates an empty binary tree.
     */
    public ArrayBinaryTree() {
        count = 0;
        tree = (T[]) new Object[DEFAULT_CAPACITY];
    }

    /**
     * Creates a binary tree with the specified element as its root.
     *
     * @param element the element which will become the root of the new tree
     */
    public ArrayBinaryTree(T element) {
        count = 1;
        tree = (T[]) new Object[DEFAULT_CAPACITY];
        tree[0] = element;
    }

    /**
     * Returns a reference to the root element.
     *
     * @return a reference to the root
     */
    @Override
    public T getRootElement() {
        if (isEmpty()) {
            return null;
        }
        return tree[0];
    }

    /**
     * Returns true if this binary tree is empty and false otherwise.
     *
     * @return true if this binary tree is empty
     */
    @Override
    public boolean isEmpty() {
        return count == 0;
    }

    /**
     * Returns the number of elements in this binary tree.
     *
     * @return the integer number of elements in this tree
     */
    @Override
    public int size() {
        return count;
    }

    /**
     * Returns true if the binary tree contains an element that matches the
     * specified target element and false otherwise.
     *
     * @param targetElement the element being sought in this tree
     * @return true if the element is in this tree
     */
    @Override
    public boolean contains(T targetElement) {
        try {
            find(targetElement);
            return true;
        } catch (ElementNotFoundException e) {
            return false;
        }
    }

    /**
     * Returns a reference to the specified target element if it is found in this
     * binary tree. Throws ElementNotFoundException if the specified target
     * element is not found in the binary tree.
     *
     * @param targetElement the element being sought in this tree
     * @return a reference to the specified target
     * @throws ElementNotFoundException if the target element is not found
     */
    @Override
    public T find(T targetElement) throws ElementNotFoundException {
        for (int i = 0; i < tree.length; i++) {
            if (tree[i] != null && tree[i].equals(targetElement)) {
                return tree[i];
            }
        }
        throw new ElementNotFoundException("ArrayBinaryTree");
    }

    /**
     * Returns a string representation of this binary tree.
     *
     * @return a string representation of this binary tree
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = iteratorInOrder();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }

    /**
     * Returns an iterator for the elements of this tree (in-order).
     *
     * @return an iterator over the elements of this tree
     */
    @Override
    public Iterator<T> iterator() {
        return iteratorInOrder();
    }

    /**
     * Returns an iterator that represents an in-order traversal on this binary tree.
     *
     * @return an iterator over the elements of this binary tree
     */
    @Override
    public Iterator<T> iteratorInOrder() {
        List<T> result = new ArrayList<>();
        inOrder(0, result);
        return result.iterator();
    }

    /**
     * Performs a recursive in-order traversal starting at the given index.
     */
    private void inOrder(int index, List<T> result) {
        if (!isValidIndex(index) || tree[index] == null) {
            return;
        }

        int left = leftChild(index);
        int right = rightChild(index);

        inOrder(left, result);
        result.add(tree[index]);
        inOrder(right, result);
    }

    /**
     * Returns an iterator that represents a pre-order traversal on this binary tree.
     *
     * @return an iterator over the elements of this binary tree
     */
    @Override
    public Iterator<T> iteratorPreOrder() {
        List<T> result = new ArrayList<>();
        preOrder(0, result);
        return result.iterator();
    }

    /**
     * Performs a recursive pre-order traversal starting at the given index.
     */
    private void preOrder(int index, List<T> result) {
        if (!isValidIndex(index) || tree[index] == null) {
            return;
        }

        int left = leftChild(index);
        int right = rightChild(index);

        result.add(tree[index]);
        preOrder(left, result);
        preOrder(right, result);
    }

    /**
     * Returns an iterator that represents a post-order traversal on this binary tree.
     *
     * @return an iterator over the elements of this binary tree
     */
    @Override
    public Iterator<T> iteratorPostOrder() {
        List<T> result = new ArrayList<>();
        postOrder(0, result);
        return result.iterator();
    }

    /**
     * Performs a recursive post-order traversal starting at the given index.
     */
    private void postOrder(int index, List<T> result) {
        if (!isValidIndex(index) || tree[index] == null) {
            return;
        }

        int left = leftChild(index);
        int right = rightChild(index);

        postOrder(left, result);
        postOrder(right, result);
        result.add(tree[index]);
    }

    /**
     * Returns an iterator that represents a level-order traversal on this binary tree.
     *
     * @return an iterator over the elements of this binary tree
     */
    @Override
    public Iterator<T> iteratorLevelOrder() {
        List<T> result = new ArrayList<>();
        if (isEmpty()) {
            return result.iterator();
        }

        Queue<Integer> queue = new LinkedList<>();
        queue.add(0);

        while (!queue.isEmpty()) {
            int index = queue.remove();
            if (!isValidIndex(index) || tree[index] == null) {
                continue;
            }

            result.add(tree[index]);

            int left = leftChild(index);
            int right = rightChild(index);

            if (isValidIndex(left) && tree[left] != null) {
                queue.add(left);
            }
            if (isValidIndex(right) && tree[right] != null) {
                queue.add(right);
            }
        }

        return result.iterator();
    }

    /**
     * Returns the index of the left child of the node at the given index.
     */
    private int leftChild(int index) {
        return 2 * index + 1;
    }

    /**
     * Returns the index of the right child of the node at the given index.
     */
    private int rightChild(int index) {
        return 2 * index + 2;
    }

    /**
     * Returns true if the given index is within the bounds of the internal array.
     */
    private boolean isValidIndex(int index) {
        return index >= 0 && index < tree.length;
    }

    /**
     * Expands the capacity of the internal array.
     */
    @SuppressWarnings("unchecked")
    protected void expandCapacity() {
        tree = Arrays.copyOf(tree, tree.length * 2);
    }
}