import java.util.ArrayList;
import java.util.List;

public class PriorityQueue {
    private List<Student> queue;

    public PriorityQueue() {
        queue = new ArrayList<>();
    }

    public int size() {
        return queue.size();
    }

    public void add(Student student) {
        queue.add(student);
        shiftUp(queue.size() - 1);
        System.out.println("Student added to the queue successfully: " + student.getInfo());
    }

    public Student pop() {
        if (queue.isEmpty()) {
            return null;
        }
        Student removed = queue.get(0);
        queue.set(0, queue.get(queue.size() - 1));
        queue.remove(queue.size() - 1);
        shiftDown(0);
        return removed;
    }

    public Student peek() {
        if (queue.isEmpty()) {
            return null;
        }
        return queue.get(0);
    }

    public void printQueue() {
        if (queue.isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        // Create a temporary queue to print priorities without modifying the original
        // queue
        PriorityQueue tempQueue = new PriorityQueue();
        tempQueue.queue.addAll(queue);
        System.out.println("Priority Queue:");
        while (!tempQueue.queue.isEmpty()) {
            System.out.println(tempQueue.pop().getInfo());
        }
    }

    private void shiftUp(int index) {
        int parent = (index - 1) / 2;
        while (index > 0 && queue.get(index).getPriority() > queue.get(parent).getPriority()) {
            Student temp = queue.get(index);
            queue.set(index, queue.get(parent));
            queue.set(parent, temp);
            index = parent;
            parent = (index - 1) / 2;
        }
    }

    private void shiftDown(int index) {
        int leftChild = 2 * index + 1;
        int rightChild = 2 * index + 2;
        int parent = index;
        int largest = parent;

        if (leftChild < queue.size() && queue.get(leftChild).getPriority() > queue.get(largest).getPriority()) {
            largest = leftChild;
        }
        if (rightChild < queue.size() && queue.get(rightChild).getPriority() > queue.get(largest).getPriority()) {
            largest = rightChild;
        }
        if (largest != parent) {
            Student temp = queue.get(parent);
            queue.set(parent, queue.get(largest));
            queue.set(largest, temp);
            shiftDown(largest);
        }
    }
}