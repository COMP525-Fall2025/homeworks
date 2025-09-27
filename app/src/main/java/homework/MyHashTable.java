package homework;

public class MyHashTable {

    int _capacity;
    String[] _keys; // string keys only
    Object[] _values; // store any value type as Object
    boolean[] _deleted; // tombstones for removed slots (linear probing)
    int _size = 0; // for tracking the size of all values in the table.
    static final double MAX_LOAD_FACTOR = 0.70; // resize when the table is 70% full

    // Constructor: initialize internal arrays.
    // Minimum capacity is 16, even if user passes smaller.
    public MyHashTable(int capacity) {
        if (capacity < 16)
            capacity = 16;
        this._capacity = capacity;
        this._keys = new String[capacity];
        this._values = new Object[capacity];
        this._deleted = new boolean[capacity];
    }

    // Return number of live entries (ignores tombstones).
    public int size() {
        return _size;
    }

    // Compute array index for a given key using our own hash function.
    // ASSUMPTION: key is not null.
    public int indexFor(String key) {
        long hash = 0L; // avoid overflow
        for (int i = 0; i < key.length(); i++) {
            hash = ((hash << 5) - hash) + key.charAt(i); // hash * 31 + c
        }
        // map to [0, capacity)
        return (int) Math.floorMod(hash, _capacity);
    }

    // Lookup; key is not null
    public Object get(String key) {
        int idx = indexFor(key);
        for (int probe = 0; probe < _capacity; probe++) {
            int i = (idx + probe) % _capacity;

            // Case 1: If this slot is never-used, the key cannot be present.
            if (isNeverUsed(i)) {
                return null;
            }

            // Case 2: If this slot holds a live matching key, return the value.
            if (isLiveMatch(i, key)) {
                return _values[i];
            }

            // Otherwise, it is a tombstone or different key → keep probing
        }

        // not found after full probe
        return null;
    }

    // Insert or update.
    // IMPORTANT: key must not be null.
    public void put(String key, Object value) {
        // you fill in here  


    }

    // Remove a key by marking tombstone.
    // IMPORTANT: key must not be null.
    public boolean remove(String key) {
        // you fill in here
        return false;
    }


    // Resize: allocate new arrays and reinsert live entries.
    private void resize(int newCapacity) {
         // you fill in here
    }

    // "Never used" means the key is null and no tombstone was set here
    private boolean isNeverUsed(int i) {
        return _keys[i] == null && !_deleted[i];
    }

    // A live match is a non-deleted slot with the same key.
    private boolean isLiveMatch(int i, String target) {
        String key = _keys[i];

        // this slot has been deleted.
        if (key == null || _deleted[i])
            return false;

        return key.equals(target);
    }

    // Ensure load factor threshold is not exceeded.
    private void ensureCapacity() {
        if ((loadFactor() > MAX_LOAD_FACTOR)) {
            resize(_capacity * 2);
        }
    }

    // Helper method: compute current load factor (size / capacity).
    private double loadFactor() {
        return (double) _size / _capacity;
    }

}
