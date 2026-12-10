// ==========================================================
// 622. Design Circular Queue
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 6 ms (Beats 4%)
// Memory     : 45.3 MB (Beats 99%)
// Link       : https://leetcode.com/problems/design-circular-queue/
// ==========================================================

class MyCircularQueue {

    int queue[];
    int front, rear, capacity, elements;

    public MyCircularQueue(int k) {
        this.queue = new int[k];
        this.front = 0;
        this.rear = -1;
        this.capacity = k;
        this.elements = 0;
    }
    
    public boolean enQueue(int value) {
        if(this.isFull()){
            return false;
        }
        this.rear = (this.rear+1)%this.capacity;
        this.queue[this.rear] = value;
        elements++;
        return true;
    }
    
    public boolean deQueue() {
        int del=-1;
        if(this.isEmpty()){
            return false;
        }
        this.front = (this.front+1)%this.capacity;
        elements--;
        return true;
    }
    
    public int Front() {
        if(this.isEmpty()){
            return -1;
        }
        return this.queue[this.front];
    }
    
    public int Rear() {
        if(this.isEmpty()){
            return -1;
        }
        return this.queue[this.rear];
    }
    
    public boolean isEmpty() {
        return this.elements == 0;
    }
    
    public boolean isFull() {
        return this.capacity == this.elements;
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