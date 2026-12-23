// ==========================================================
// 460. LFU Cache
// Difficulty : Hard
// Language   : Java
// Solution   : #1
// Runtime    : 47 ms (Beats 95%)
// Memory     : 135.1 MB (Beats 73%)
// Link       : https://leetcode.com/problems/lfu-cache/
// ==========================================================

class LFUCache {

    class Node{
        int key, value, freq;
        Node next, prev;
        Node(int key, int value, int freq){
            this.key = key;
            this.value = value;
            this.freq = freq;
        }
    }

    class DLL{
        Node head = new Node(-1,-1,-1);
        Node tail = new Node(-1,-1,-1);
        int size = 0;

        DLL(){
            head.next = tail;
            tail.prev = head;
        }

        void addNode(Node newNode){
            Node oldNext = head.next;

            newNode.next = oldNext;
            oldNext.prev = newNode;
            head.next = newNode;
            newNode.prev = head;

            size++;
        }

        void delNode(Node oldNode){
            Node oldNext = oldNode.next;
            Node oldPrev = oldNode.prev;

            oldPrev.next = oldNext;
            oldNext.prev = oldPrev;

            size--;
        }

        Node removeLast(){
            Node last = tail.prev;
            delNode(last);
            return last;
        }
    }

    HashMap<Integer, Node> map = new  HashMap<>();
    HashMap<Integer, DLL> freqMap = new HashMap<>();
    int capacity, minFreq;

    public LFUCache(int capacity) {
        this.capacity = capacity;
    }

    void updateFreq(Node node){
        int oldFreq = node.freq;
        DLL oldList = freqMap.get(oldFreq);
        oldList.delNode(node);

        if(oldFreq == minFreq && oldList.size == 0){
            minFreq++;
        }

        node.freq++;

        DLL newList = freqMap.get(node.freq);
        if(newList == null){
            newList = new DLL();
            freqMap.put(node.freq, newList);
        }

        newList.addNode(node);
    }
    
    public int get(int key) {
        if(!map.containsKey(key)){
            return -1;
        }
        Node node = map.get(key);
        updateFreq(node);
        return node.value;
    }
    
    public void put(int key, int value) {
        if(capacity == 0){
            return;
        }

        //key already exists
        if(map.containsKey(key)){
            Node node = map.get(key);
            node.value = value;
            updateFreq(node);
            return;
        }

        //cache is full
        if(map.size() == capacity){
            DLL minList = freqMap.get(minFreq);
            Node lru = minList.removeLast();
            map.remove(lru.key);
        }

        //Create new node
        Node newNode = new  Node(key, value, 1);
        minFreq = 1;
        DLL list = freqMap.get(1);
        if(list == null){
            list = new DLL();
            freqMap.put(1, list);
        }

        list.addNode(newNode);
        map.put(key, newNode);
    }
}

/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */