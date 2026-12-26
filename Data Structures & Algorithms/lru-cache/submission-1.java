class Node{
    int key;
    int value;
    Node prev;
    Node next;

    public Node(int key,int val){
        this.key = key;
        this.value = val;
        this.prev = null;
        this.next = null;
    }
}

class LRUCache {

    private int cap;
    private HashMap<Integer,Node> cache;
    private Node left; // least recently used
    private Node right; // most recently used

    public LRUCache(int capacity) {
        this.cap = capacity;
        this.cache = new HashMap<>();
        this.left = new Node(0,0);
        this.right = new Node(0,0);
        this.left.next = this.right;
        this.right.prev = this.left;
        
    }

    private void remove (Node node){
        Node prev = node.prev; 
        Node next = node.next;
        prev.next = next;
        next.prev = prev;
    }

    private void insert(Node node){
        // left ⇄ [A] ⇄ [B] ⇄ right
        Node prev = this.right.prev;
        prev.next = node; // connect new node
        node.prev = prev ;// arrow backwoards
        node.next = this.right; // forward arraw
        this.right.prev = node;// right's backward arrow now //points to C instead of B
    }
    
    public int get(int key) {
        //look into hashmap
        if(cache.containsKey(key)){
            Node node = cache.get(key);
            remove(node);
            insert(node);
            return node.value;
        }
        //remove the node
        //insert new node
        return -1;
        
    }
    
    public void put(int key, int value) {
        if(cache.containsKey(key)){
            remove(cache.get(key));
        }
        Node newNode = new Node(key,value);
        cache.put(key,newNode);
        insert(newNode);

        if(cache.size()>cap){
            Node lru = this.left.next;
            remove(lru);
            cache.remove(lru.key);
        }
        
    }
}
