package doubleendedque;

/**
 *
 * @author sayyam
 */
public class DEQ<T> {
    
    class Node {
        T data;
        Node next;
        Node pre;
        
        Node(T value) {
            this.data = value;
        }
    }
    
    Node Front, Rear = null;
    int count = 0;
    
    public boolean isEmpty() {
        return Front == null;
    }
    
    public void enqueueFront(T value) {
        Node n = new Node(value);
        if (isEmpty()) {
            Front = Rear = n;
        } else {
            n.next = Front; // New node points to current Front
            Front.pre = n;  // Current Front's previous points to new node
            Front = n;      // Update Front
        }
        count++;
    }
    
    public void enqueueRear(T value) {
        Node n = new Node(value);
        if (isEmpty()) {
            Front = Rear = n;
        } else {
            Rear.next = n; // Current Rear's next points to new node
            n.pre = Rear;  // New node's previous points to current Rear
            Rear = n;      // Update Rear
        }
        count++;
    }
    
    public T dequeueRear() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return null;
        } else {
            T value = Rear.data;
            Rear = Rear.pre; // Move Rear backward
            count--;
            if (Rear == null) {
                Front = null; // Queue is now empty
            } else {
                Rear.next = null; // Remove stale reference
            }
            return value;
        }
    }
    
    public T dequeueFront() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return null;
        } else {
            T value = Front.data;
            Front = Front.next; // Move Front forward
            count--;
            if (Front == null) {
                Rear = null; // Queue is now empty
            } else {
                Front.pre = null; // Remove stale reference
            }
            return value;
        }
    }
    
    public T peekFront() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return null;
        }
        return Front.data;
    }
    
    public T peekRear() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return null;
        }
        return Rear.data;
    }
    
    public void traverse() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
        } else {
            Node temp = Front;
            System.out.print("F<-- ");
            while (temp != null) {
                System.out.print(temp.data);
                temp = temp.next;
                if (temp != null) {
                    System.out.print(", ");
                }
            }
            System.out.println(" -->R");
        }
    }
    
    public int getSize() {
        return count;
    }
}
