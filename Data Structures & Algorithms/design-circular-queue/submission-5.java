class MyCircularQueue {

    private Node front;
    private Node rear;
    private int size;
    private final int k;

    public MyCircularQueue(int k) {
        this.front = new Node();
        this.rear = new Node();
        this.size = 0;
        this.k = k;

        this.rear.next = this.front;
        this.front.prev = this.rear;
    }
    
    public boolean enQueue(int value) {
        if(k == size) {
            return false;
        }

        Node newNode = new Node();
        newNode.value = value;
        newNode.next = rear.next;
        newNode.prev = rear;
        
        rear.next = newNode;
        newNode.next.prev = newNode;
        size++;

        return true;
    }
    
    public boolean deQueue() {
        if(size == 0) {
            return false;
        }

        Node temp = front.prev.prev;
        temp.next = front;
        front.prev = temp;

        size--;

        return true;
    }
    
    public int Front() {
        if(size == 0) {
            return -1;
        }
        return front.prev.value;
    }
    
    public int Rear() {
        if(size == 0) {
            return -1;
        }
        return rear.next.value;
    }
    
    public boolean isEmpty() {
        return size == 0;
    }
    
    public boolean isFull() {
        return size == k;
    }

    class Node {
        Node prev;
        Node next;
        int value;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */