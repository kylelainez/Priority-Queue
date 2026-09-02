import java.util.ArrayList;
import java.util.List;

class Student {
    private String name;
    private String redId;
    private String email;
    private double gpa; // 0.0 - 4.0
    private int units; // 0 - 150

    public Student(String name, String redId, String email, double gpa, int units) {
        if (gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        }

        if (units < 0 || units > 150) {
            throw new IllegalArgumentException("Units must be between 0 and 150");
        }

        this.name = name;
        this.redId = redId;
        this.email = email;
        this.gpa = gpa;
        this.units = units;
    }

    public double getPriority() {
        double normalGPA = gpa / 4.0;
        double normalUnits = units / 150.0;
        double priority = (normalGPA * 0.3) + (normalUnits * 0.7);
        return priority;
    }

    public String getName() {
        return name;
    }

    public String getRedId() {
        return redId;
    }

    public String getInfo() {
        return String.format("Name:%s, Red ID:%s, Priority:%.2f", name, redId, getPriority());
    }
}

class PriorityQueue {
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
        System.out.println("Priority Queue:");
        int queueNumber = 1;
        for (Student student : queue) {
            System.out.print("Queue #" + queueNumber + ": ");
            System.out.println(student.getInfo());
            queueNumber++;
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