public class QueueLinkedListTester {
    public static void main(String[] args){
        System.out.println("===== QueueLinkedList Tester =====\n");

        // Create a queue of Integers
        QueueLinkedList<Integer> queue = new QueueLinkedList<>();

        //Adding values to queue
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);

        //Printing all information about queue
        System.out.println("=================================");
        System.out.println("CHECKING QUEUE");
        System.out.println("=================================");
        System.out.println("Queue elements: " + queue.toString());
        System.out.println("Size of Queue: " + queue.size());
        System.out.println("Queue is empty: " + queue.isEmpty());
        System.out.println("First  element of queue: " + queue.first());
        System.out.println("================================\n");

        //Dequeing the elements from queue
        System.out.println("================================");
        System.out.println("DEQUEUE THE QUEUE");
        System.out.println("================================");
        System.out.println("Removing element: " + queue.dequeue());
        System.out.println("Removing element: " + queue.dequeue());
        System.out.println("================================\n");

        //Printing all information about queue
        System.out.println("================================");
        System.out.println("CHECKING QUEUE");
        System.out.println("================================");
        System.out.println("Queue elements: " + queue.toString());
        System.out.println("Size of Queue: " + queue.size());
        System.out.println("Queue is empty: " + queue.isEmpty());
        System.out.println("First  element of queue: " + queue.first());
        System.out.println("===============================");
    }
}
s