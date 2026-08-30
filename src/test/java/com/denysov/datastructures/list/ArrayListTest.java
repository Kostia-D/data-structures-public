package com.denysov.datastructures.list;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ArrayListTest extends AbstractListTest {

    @Override
    protected List<String> getList() {
        return new ArrayList<>();
    }

    @Test
    public void testConstructorWithInitialCapacityThrowsExceptionForNegativeValue() {
        assertThrows(IllegalArgumentException.class, () -> new ArrayList<>(-2));
    }

    @Test
    public void testArrayListWithZeroInitialCapacityWorksCorrectly() {
        ArrayList<String> arrayList = new ArrayList<>(0);
        assertEquals(0, arrayList.size());
        arrayList.add("A");
        assertEquals(1, arrayList.size());
        arrayList.add(null);
        assertEquals(2, arrayList.size());
        arrayList.add("B");
        assertEquals(3, arrayList.size());
        assertEquals("A", arrayList.get(0));
        assertNull(arrayList.get(1));
        assertEquals("B", arrayList.get(2));
        assertEquals(3, arrayList.size());
    }
}
