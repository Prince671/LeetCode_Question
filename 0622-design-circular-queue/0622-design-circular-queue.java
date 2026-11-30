class MyCircularQueue {
    int circularQueue[];
    int front;
    int rear;
    int k;

    public MyCircularQueue(int k) {
        this.k = k;
        circularQueue = new int[k];
        front = -1;
        rear = -1;
    }

    public boolean enQueue(int value) {
        if (isFull()) {
            return false;
        }

        if (isEmpty()) {
            front = 0;
        }

        rear = (rear + 1) % k;
        circularQueue[rear] = value;

        return true;
    }

    public boolean deQueue() {
        if (isEmpty()) {
            return false;
        }

        // Removing the last remaining element
        if (front == rear) {
            front = -1;
            rear = -1;
        } else {
            front = (front + 1) % k;
        }

        return true;
    }

    public int Front() {
        return isEmpty() ? -1 : circularQueue[front];
    }

    public int Rear() {
        return isEmpty() ? -1 : circularQueue[rear];
    }

    public boolean isEmpty() {
        return front == -1;
    }

    public boolean isFull() {
        return (rear + 1) % k == front;
    }
}