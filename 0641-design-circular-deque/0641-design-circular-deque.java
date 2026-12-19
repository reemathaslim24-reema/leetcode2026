class MyCircularDeque {

    int queue[];
    int front;
    int rear;
    int k;
    int count;

    public MyCircularDeque(int k) {
        queue = new int[k];
        this.k = k;
        front = 0;
        rear = -1;
        count = 0;
    }

    public boolean insertFront(int value) {
        if (isFull()) {
            return false;
        }

        front = (front - 1 + k) % k;

        if (count == 0) {
            rear = front;
        }

        queue[front] = value;
        count++;

        return true;
    }

    public boolean insertLast(int value) {
        if (isFull()) {
            return false;
        }

        rear = (rear + 1 + k) % k;

        if (count == 0) {
            front = rear;
        }

        queue[rear] = value;
        count++;

        return true;
    }

    public boolean deleteFront() {
        if (isEmpty()) {
            return false;
        }

        if (count == 1) {
            front = 0;
            rear = -1;
        } else {
            front = (front + 1) % k;
        }

        count--;
        return true;
    }

    public boolean deleteLast() {
        if (isEmpty()) {
            return false;
        }

        if (count == 1) {
            front = 0;
            rear = -1;
        } else {
            rear = (rear - 1 + k) % k;
        }

        count--;
        return true;
    }

    public int getFront() {
        if (isEmpty()) {
            return -1;
        }

        return queue[front];
    }

    public int getRear() {
        if (isEmpty()) {
            return -1;
        }

        return queue[rear];
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == k;
    }
}