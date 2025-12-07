import java.util.Arrays;

public class Sorting {
    public static void main(String[] args) {
        //Exercise 1, Shell Sort

        //Create arrays
        Integer[] shellSortArray1 = {9, 6, 8, 12, 3, 1, 7};
        Integer[] shellSortArray2 = new Integer[10];
        Integer[] shellSortArray3 = new Integer[20];

        //Use custom build function to create fill array 2 and 3 with random elements from 1 to 100
        arrayRandomizer(shellSortArray2);
        arrayRandomizer(shellSortArray3);

        //Print header
        System.out.println("Shell Sort");

        //Print Unsorted arrays
        System.out.println("UNSORTED");
        System.out.println(Arrays.toString(shellSortArray1));
        System.out.println(Arrays.toString(shellSortArray2));
        System.out.println(Arrays.toString(shellSortArray3));

        //Use shellSort to sort arrays
        shellSort(shellSortArray1, false);
        shellSort(shellSortArray2, false);
        shellSort(shellSortArray3, false);

        //Check if arrays is sorted properly
        System.out.println("SORTED");
        System.out.println(Arrays.toString(shellSortArray1));
        System.out.println(Arrays.toString(shellSortArray2));
        System.out.println(Arrays.toString(shellSortArray3));
        System.out.println();
        System.out.println();

        //Exercise 2, Bubble Sort
        Integer[] bubbleSortArray1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        Integer[] bubbleSortArray2 = new Integer[10];

        //Use custom build function to create fill array  with random elements from 1 to 100
        arrayRandomizer(bubbleSortArray2);

        //Copy arrays
        Integer[] copy1 = Arrays.copyOf(bubbleSortArray1, bubbleSortArray1.length);
        Integer[] copy2 = Arrays.copyOf(bubbleSortArray2, bubbleSortArray2.length);

        //Print header
        System.out.println("Bubble Sort");

        //Print Unsorted arrays
        System.out.println("UNSORTED");
        System.out.println(Arrays.toString(bubbleSortArray1));
        System.out.println(Arrays.toString(bubbleSortArray2));

        //Use Buble Sort without swapflag to sort arrays
        bubbleSort(bubbleSortArray1, false);
        bubbleSort(bubbleSortArray2, false);

        //Use Buble Sort with swapflag to sort arrays
        bubbleSort2(copy1, false);
        bubbleSort2(copy2, false);

        //Check if Buble Sort without swapflag sorted arrays properly
        System.out.println();
        System.out.println("Bubble Sort without swapflag");
        System.out.println("SORTED");
        System.out.println(Arrays.toString(bubbleSortArray1));
        System.out.println(Arrays.toString(bubbleSortArray2));

        //Check if Buble Sort with swapflag sorted arrays properly
        System.out.println();
        System.out.println("Bubble Sort with swapflag");
        System.out.println("SORTED");
        System.out.println(Arrays.toString(copy1));
        System.out.println(Arrays.toString(copy2));
        System.out.println();
        System.out.println();


        //Exercise 3

        //Create arrays
        Integer[] sortedArray10 = new Integer[10];
        Integer[] sortedArray100 = new Integer[100];
        Integer[] sortedArray1000 = new Integer[1000];

        Integer[] randomizedArray10 = new Integer[10];
        Integer[] randomizedArray100 = new Integer[100];
        Integer[] randomizedArray1000 = new Integer[1000];

        //Use custom build function to fill arrays with consecutive numbers
        arrayFiller(sortedArray10);
        arrayFiller(sortedArray100);
        arrayFiller(sortedArray1000);

        //Use custom build function to fill arrays with random elements from 1 to 100
        arrayRandomizer(randomizedArray10);
        arrayRandomizer(randomizedArray100);
        arrayRandomizer(randomizedArray1000);

        //Print speed and Comparisons of Shell Sort
        testSort(Sorting::shellSort, "Shell Sort",
                sortedArray10, randomizedArray10,
                sortedArray100, randomizedArray100,
                sortedArray1000, randomizedArray1000);

        //Print speed and Comparisons of Bubble Sort
        testSort(Sorting::bubbleSort, "Bubble Sort",
                sortedArray10, randomizedArray10,
                sortedArray100, randomizedArray100,
                sortedArray1000, randomizedArray1000);

        //Print speed and Comparisons of Bubble Sort with flags
        testSort(Sorting::bubbleSort2, "Bubble Sort 2",
                sortedArray10, randomizedArray10,
                sortedArray100, randomizedArray100,
                sortedArray1000, randomizedArray1000);



//        System.out.println("Shell Sort");
//        System.out.println("Sorted 10 elements");
//        executionTime(() -> shellSort(Arrays.copyOf(sortedArray10, sortedArray10.length), false));
//        shellSort(Arrays.copyOf(sortedArray10, sortedArray10.length), true);
//        System.out.println();
//        System.out.println("Unsorted 10 elements");
//        executionTime(() -> shellSort(Arrays.copyOf(randomizedArray10, randomizedArray10.length), false));
//        shellSort(Arrays.copyOf(randomizedArray10, randomizedArray10.length), true);
//        System.out.println();
//        System.out.println("Sorted 100 elements");
//        executionTime(() -> shellSort(Arrays.copyOf(sortedArray100, sortedArray100.length), false));
//        shellSort(Arrays.copyOf(sortedArray100, sortedArray100.length), true);
//        System.out.println();
//        System.out.println("Unsorted 100 elements");
//        executionTime(() -> shellSort(Arrays.copyOf(randomizedArray100, randomizedArray100.length), false));
//        shellSort(Arrays.copyOf(randomizedArray100, randomizedArray100.length), true);
//        System.out.println();
//        System.out.println("Sorted 1000 elements");
//        executionTime(() -> shellSort(Arrays.copyOf(sortedArray1000, sortedArray1000.length), false));
//        shellSort(Arrays.copyOf(sortedArray1000, sortedArray1000.length), true);
//        System.out.println();
//        System.out.println("Unsorted 1000 elements");
//        executionTime(() -> shellSort(Arrays.copyOf(randomizedArray1000, randomizedArray1000.length), false));
//        shellSort(Arrays.copyOf(randomizedArray1000, randomizedArray1000.length), true);
//
//
//        //Print speed of Bubble Sort
//        System.out.println();
//        System.out.println("Bubble Sort");
//        System.out.println("Sorted 10 elements");
//        executionTime(() -> bubbleSort(Arrays.copyOf(sortedArray10, sortedArray10.length), false));
//        System.out.println();
//        System.out.println("Unsorted 10 elements");
//        executionTime(() -> bubbleSort(Arrays.copyOf(randomizedArray10, randomizedArray10.length), false));
//        System.out.println();
//        System.out.println("Sorted 100 elements");
//        executionTime(() -> bubbleSort(Arrays.copyOf(sortedArray100, sortedArray100.length), false));
//        System.out.println();
//        System.out.println("Unsorted 100 elements");
//        executionTime(() -> bubbleSort(Arrays.copyOf(randomizedArray100, randomizedArray100.length), false));
//        System.out.println();
//        System.out.println("Sorted 1000 elements");
//        executionTime(() -> bubbleSort(Arrays.copyOf(sortedArray1000, sortedArray1000.length), false));
//        System.out.println();
//        System.out.println("Unsorted 1000 elements");
//        executionTime(() -> bubbleSort(Arrays.copyOf(randomizedArray1000, randomizedArray1000.length), false));
//
//        //Print speed of Bubble Sort with flag
//        System.out.println();
//        System.out.println("Bubble Sort with flag");
//        System.out.println("Sorted 10 elements");
//        executionTime(() -> bubbleSort2(Arrays.copyOf(sortedArray10, sortedArray10.length), false));
//        System.out.println();
//        System.out.println("Unsorted 10 elements");
//        executionTime(() -> bubbleSort2(Arrays.copyOf(randomizedArray10, randomizedArray10.length), false));
//        System.out.println();
//        System.out.println("Sorted 100 elements");
//        executionTime(() -> bubbleSort2(Arrays.copyOf(sortedArray100, sortedArray100.length), false));
//        System.out.println();
//        System.out.println("Unsorted 100 elements");
//        executionTime(() -> bubbleSort2(Arrays.copyOf(randomizedArray100, randomizedArray100.length), false));
//        System.out.println();
//        System.out.println("Sorted 1000 elements");
//        executionTime(() -> bubbleSort2(Arrays.copyOf(sortedArray1000, sortedArray1000.length), false));
//        System.out.println();
//        System.out.println("Unsorted 1000 elements");
//        executionTime(() -> bubbleSort2(Arrays.copyOf(randomizedArray1000, randomizedArray1000.length), false));

    }
    @FunctionalInterface
    interface SortFunction<T>
    {
        //For passing sorting methods as arguments(shellSort, bubbleSort, bubbleSort2)
        void sort(T[] array, boolean showOutput);
    }

    public static void arrayRandomizer(Integer[] array)
    {
        //This function fills array with random values from 1 to 100

        for(int i = 0; i < array.length; i++){
            int value = (int)(Math.random() * 100) + 1;
            array[i] = value;
        }
    }

    public static void arrayFiller(Integer[] array)
    {
        //Fill array with consecutive numbers from 1 to inf
        for(int i = 0; i < array.length; i++){
            array[i] = i + 1;
        }
    }

    public static <T>void swap(T[] array, int index1, int index2)
    {
        //This function swaps two general objects in array

        T temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;
    }

    public static <T extends Comparable<T>> void testSort(
            SortFunction<T> sortMethod,
            String sortName,
            T[] sortedArray10, T[] randomArray10,
            T[] sortedArray100, T[] randomArray100,
            T[] sortedArray1000, T[] randomArray1000)
    {
        //Run sorting test for 10,100 and 1000 elements for both sorted and unsorted arrays
        System.out.println("====================================");
        System.out.println(sortName);
        System.out.println("====================================");

        runSortCase(sortMethod, sortedArray10, randomArray10, 10, sortName);
        runSortCase(sortMethod, sortedArray100, randomArray100, 100, sortName);
        runSortCase(sortMethod, sortedArray1000, randomArray1000, 1000, sortName);
    }
    public static <T extends Comparable<T>> void runSortCase(
            SortFunction<T> sortMethod, T[] sorted, T[] random, int size, String sortName) {
        //For sorted array
        System.out.println("Sorted " + size + " elements");
        //Run execution time test
        executionTime(() -> sortMethod.sort(Arrays.copyOf(sorted, sorted.length), false),
                sortName + " (" + size + " sorted)");
        //Run comparison test
        sortMethod.sort(Arrays.copyOf(sorted, sorted.length), true);
        System.out.println();

        //For unsorted array
        System.out.println("Unsorted " + size + " elements");
        //Run execution time test
        executionTime(() -> sortMethod.sort(Arrays.copyOf(random, random.length), false),
                sortName + " (" + size + " unsorted)");
        //Run comparison test
        sortMethod.sort(Arrays.copyOf(random, random.length), true);
        System.out.println();
    }

    public static void executionTime(Runnable function, String label)
    {
        long start = System.nanoTime();
        function.run();  //Call the passed function
        long end = System.nanoTime();
        System.out.println(label + " -> " + (end - start) / 1_000_000.0 + " ms");
    }

    public static <T extends Comparable<T>> void shellSort(T[] array, boolean showOutput)
    {
        //Shell sort algorithm implementation
        int gap = array.length / 2; // Initial gap half of array size
        int comparisonMade = 0; // Count comparison
        int swapMade = 0; // Count swaps

        while(gap > 0){
            boolean swapflag = true;

            while(swapflag){
                swapflag = false;

                for(int i = 0; i < array.length - gap; i++){
                    comparisonMade++; //Count total copmareTo() calls

                    if(array[i].compareTo(array[i +gap]) >= 1){
                        swap(array, i, i +gap);

                        swapMade++; //Count total swaps
                        swapflag = true;
                    }
                }
            }

            gap = gap / 2;
        }

        if(showOutput) {
            System.out.println(".compareTo() was used " + comparisonMade + " times");
            System.out.println("swap() was used " + swapMade + " times");
        }
    }

    public static <T extends Comparable<T>> void bubbleSort(T[] data, boolean showOutput)
    {
        //Bubble sort algorithm implementation
        int position, scan;
        T temp;
        int comparisonMade = 0; // Count comparison
        int swapMade = 0; // Count swaps

        for (position = data.length - 1; position >= 0; position--)
        {
            for (scan = 0; scan <= position - 1; scan++)
            {
                comparisonMade++; //Count total copmareTo() calls

                if (data[scan].compareTo(data[scan+1]) > 0) {
                    swap(data, scan, scan + 1);

                    swapMade++; //Count total swaps
                }
            }
        }

        if(showOutput) {
            System.out.println(".compareTo() was used " + comparisonMade + " times");
            System.out.println("swap() was used " + swapMade + " times");
        }
    }

    public static <T extends Comparable<T>> void bubbleSort2(T[] data, boolean showOutput)
    {
        //Bubble sort with swapflag algorithm implementation
        int position = data.length - 1;
        int scan;
        T temp;
        boolean swapflag = true;
        int comparisonMade = 0; // Count comparison
        int swapMade = 0; // Count swaps

        while(swapflag)
        {
            swapflag = false;
            for (scan = 0; scan <= position - 1; scan++)
            {
                comparisonMade++; //Count total copmareTo() calls

                if (data[scan].compareTo(data[scan+1]) > 0) {
                    swap(data, scan, scan + 1);

                    swapMade++; //Count total swaps
                    swapflag = true; //Trigger another pass
                }
            }
            position--;
        }

        if(showOutput) {
            System.out.println(".compareTo() was used " + comparisonMade + " times");
            System.out.println("swap() was used " + swapMade + " times");
        }
    }

}