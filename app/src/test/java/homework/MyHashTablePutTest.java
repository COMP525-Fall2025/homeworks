package homework;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MyHashTablePutTest {

    private MyHashTable map;

    @BeforeEach
    void setup() {
        map = new MyHashTable(5);
    }

    @Test
    void put_insertsNewKeys_andUpdatesSize() {
        assertEquals(0, map.size());
        map.put("A", 1);
        map.put("B", 2);
        assertEquals(2, map.size());
        assertEquals(1, map.get("A"));
        assertEquals(2, map.get("B"));
    }

    @Test
    void put_updatesExistingKey_doesNotChangeSize() {
        map.put("A", 10);
        assertEquals(1, map.size());
        map.put("A", 20);
        assertEquals(1, map.size());
        assertEquals(20, map.get("A"));
    }

    @Test
    void put_handlesCollisions_linearProbing() {
        map.put("Aa", 100); // collides with "BB"
        map.put("BB", 200);
        assertEquals(2, map.size());
        assertEquals(100, map.get("Aa"));
        assertEquals(200, map.get("BB"));
    }
}
