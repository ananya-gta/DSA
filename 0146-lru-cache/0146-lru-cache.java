class LRUCache {

    private static class Node {
        int key, value;
        Node prev, next;
        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    int capacity;
    Map<Integer, Node> map = new HashMap<>();
    Node head = new Node(0,0);
    Node tail = new Node(0,0);

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        Node node = map.get(key); // [1, value]
        if (node == null) return -1;
        remove(node); // remove the node from the current position and 
        moveToFront(node); // move it to the front
        return node.value;
    }
    
    public void put(int key, int value) {
        if (capacity <= 0) return;

        // update val if already present
        Node node = map.get(key);
        if (node != null) {
            node.value = value;
            remove(node);
            moveToFront(node);
            return;
        }

        // remove LRU if cpacity is full
        if (map.size() == capacity) {
            Node lru = tail.prev;
            remove(lru);
            map.remove(lru.key);
        }

        // put new value
        Node newNode = new Node(key, value);
        moveToFront(newNode);
        map.put(key, newNode);

    }

    // head <-> [1,100] <-> [2,200] <-> [3,345] <-> [4, 567] <-> tail
    
    // add [5,500] -> head <-> [5, 500] <-> [1,100] <-> [2,200] <-> [3,345] <-> [4, 567] <-> tail
    void moveToFront(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    // remove [2,200]
    void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */