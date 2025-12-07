import java.util.Iterator;

public class HeapSortTester {
    public static void main(String[] args) {
//        ArrayHeap<Integer> heap = new ArrayHeap<>();
//        Integer[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
//        heap.heapify(array);
//        for (Iterator<Integer> it = heap.iteratorLevelOrder(); it.hasNext(); ) {
//            int elem = it.next();
//            System.out.print(elem + " ");
//        }
        HeapSort<Integer> sort = new HeapSort<>();
        Integer[] array1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        Integer[] array2 = {10, 20, 15, 35, 21, 134, 234, 1};

        sort.HeapSort(array1);
        sort.HeapSort(array2);

        System.out.println("Initially Sorted array: ");
        for(int elem : array1){
            System.out.print(elem + " ");
        }
        System.out.println("\nInitially Unsorted array: ");
        for(int elem : array2) {
            System.out.print(elem + " ");
        }
    }
}