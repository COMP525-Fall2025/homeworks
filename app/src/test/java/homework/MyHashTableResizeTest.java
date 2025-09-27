package homework;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MyHashTableResizeTest {

    private MyHashTable map;

    @BeforeEach
    void setup() {
        map = new MyHashTable(5); // small to force resizes
    }

    @Test
    void resize_preservesEntries_afterThresholdExceeded() {
        for (int i = 0; i < 100; i++) {
            map.put("K" + i, i);
        }
        assertEquals(100, map.size());

        // Spot checks
        assertEquals(0, map.get("K0"));
        assertEquals(42, map.get("K42"));
        assertEquals(99, map.get("K99"));
    }

    @Test
    void resize_afterDeletes_keepsRemainingKeys_andRemovesDeleted() {
        for (int i = 0; i < 50; i++) map.put("K" + i, i);
        for (int i = 0; i < 50; i += 2) map.remove("K" + i);

        for (int i = 50; i < 120; i++) map.put("K" + i, i); // should trigger resize
        assertEquals(95, map.size()); // 25 kept + 70 new

        assertNull(map.get("K0")); // deleted
        assertEquals(1, map.get("K1")); // kept
        assertEquals(119, map.get("K119")); // newly inserted
    }

    @Test
    void resize_withCollisionClusters_allKeysRemainAccessible() {
        map.put("Aa", 1);
        map.put("BB", 2);   // collides with Aa
        map.put("FB", 3);
        map.put("Ea", 4);   // collides with FB

        // Force resize
        for (int i = 0; i < 50; i++) map.put("X" + i, i);

        assertEquals(54, map.size());
        assertEquals(1, map.get("Aa"));
        assertEquals(2, map.get("BB"));
        assertEquals(3, map.get("FB"));
        assertEquals(4, map.get("Ea"));
    }
}
