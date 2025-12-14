package dataStructures;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class HashChainsTest {

    private HashChains h;

    @Before
    public void setUp() {
        h = new HashChains(11);
    }
    @Test
    public void testPutAndGet() {
        h.put(80, 80);
        h.put(40, 40);

        assertEquals(80, h.get(80));
        assertEquals(40, h.get(40));
        assertNull(h.get(99)); 
    }

    @Test
    public void testCollisionChaining() {
        h.put(2, 2);
        h.put(13, 13);
        h.put(24, 24);
        h.put(46, 46);

        assertEquals(2, h.get(2));
        assertEquals(13, h.get(13));
        assertEquals(24, h.get(24));
        assertEquals(46, h.get(46));
    }

    @Test
    public void testSizeAndIsEmpty() {
        assertTrue(h.isEmpty());
        assertEquals(0, h.size());

        h.put(80, 80);
        h.put(40, 40);
        h.put(65, 65);

        assertFalse(h.isEmpty());
        assertEquals(3, h.size());
    }

    @Test
    public void testRemove() {
        h.put(80, 80);
        h.put(40, 40);

        Object removed = h.remove(80);
        assertEquals(80, removed);
        assertNull(h.get(80));
        assertEquals(1, h.size());
        assertNull(h.remove(999));
    }

    @Test
    public void testUpdateElement() {
        h.put(7, 7);

        Object oldValue = h.updateElement(7, 29);

        assertEquals(7, oldValue);      
        assertEquals(29, h.get(7));     
        assertEquals(1, h.size());       
    }

    @Test
    public void testUpdateKey() {
        h.put(7, 29);

        Object value = h.updateKey(7, 17);

        assertEquals(29, value);     
        assertNull(h.get(7));        
        assertEquals(29, h.get(17));  
    }

    @Test
    public void testDelete() {
        h.put(17, 50);

        h.delete(17);

        assertNull(h.get(17));
        assertEquals(0, h.size());
    }
}
