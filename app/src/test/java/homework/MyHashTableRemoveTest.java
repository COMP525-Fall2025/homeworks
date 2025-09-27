package homework;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MyHashTableRemoveTest {

    private MyHashTable map;

    @BeforeEach
    void setup() {
        map = new MyHashTable(5);
    }

    @Test
    void remove_existingKey_decrementsSize_andReturnsTrue() {
        map.put("X", 1);
        assertEquals(1, map.size());
        assertTrue(map.remove("X"));
        assertEquals(0, map.size());
        assertNull(map.get("X"));
    }

    @Test
    void remove_nonExistentKey_returnsFalse_sizeUnchanged() {
        map.put("Y", 2);
        assertEquals(1, map.size());
        assertFalse(map.remove("Z"));
        assertEquals(1, map.size());
    }

    @Test
    void remove_thenReinsertSameKey_reusesSlot_andSizeCorrect() {
        map.put("K", 1);
        assertTrue(map.remove("K"));
        assertEquals(0, map.size());
        map.put("K", 99);
        assertEquals(1, map.size());
        assertEquals(99, map.get("K"));
    }

    @Test
    void remove_fromCollisionCluster_keepsOtherKeysReachable() {
        map.put("Aa", 10);
        map.put("BB", 20); // collides with Aa
        assertTrue(map.remove("Aa"));
        assertEquals(1, map.size());
        assertNull(map.get("Aa"));
        assertEquals(20, map.get("BB"));
    }
}
