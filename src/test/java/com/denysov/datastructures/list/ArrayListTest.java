package com.denysov.datastructures.list;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// add value to the end of the list
//void add(Object value);

// [A, B, C, null, null] size = 3
// add (D, [0,1,2,3]) => add(F, 4)
// we can add value by index between [0, size]
// otherwise throw new IndexOutOfBoundsException
//void add(Object value, int index);

// we can remove value by index between [0, size - 1]
// otherwise throw new IndexOutOfBoundsException

// [A, B, C] remove = 0
// [B (index = 0) , C (index = 1)]
//Object remove(int index);

// [A, B, C, null, null] size = 3
// we can get value by index between [0, size - 1]
// otherwise throw new IndexOutOfBoundsException
//Object get(int index);

// we can set value by index between [0, size - 1]
// otherwise throw new IndexOutOfBoundsException
//Object set(Object value, int index);

//void clear();

//int size();

//boolean isEmpty();

//boolean contains(Object value);

// [A, B, A, C] indexOf(A) -> 0
// -1 if not exist
//int indexOf(Object value);

// [A, B, A, C] lastIndexOf(A) -> 2
//int lastIndexOf(Object value);

// [A, B, C]
//String toString();

public class ArrayListTest extends AbstractListTest {

    @Override
    protected List getList() {
        return new ArrayList();
    }

//    @Test
//    public void testAddToListTwoValues() {
//        ArrayList arrayList = new ArrayList();
//        arrayList.add("A");
//        arrayList.add("B");
//
//        assertEquals(2, arrayList.size());
//        assertEquals("A", arrayList.get(0));
//        assertEquals("B", arrayList.get(1));
//
//    }
//
//    @Test
//    public void testAddAndGetWorkCorrectlyAndChangeSize() {
//        ArrayList arrayList = new ArrayList(2);
//        arrayList.add("A");
//        arrayList.add("B");
//
//        assertEquals(2, arrayList.size());
//        assertEquals("A", arrayList.get(0));
//        assertEquals("B", arrayList.get(1));
//
//        arrayList.add("C");
//
//        assertEquals(3, arrayList.size());
//        assertEquals("C", arrayList.get(2));
//    }
//
//    @Test
//    public void testAddValueByIndexWorkCorrectly() {
//        ArrayList arrayList = new ArrayList(3);
//        arrayList.add("A");
//        arrayList.add("B");
//        arrayList.add("C");
//
//        arrayList.add("D", 1);
//
//        assertEquals(4, arrayList.size());
//        assertEquals("A", arrayList.get(0));
//        assertEquals("D", arrayList.get(1));
//        assertEquals("B", arrayList.get(2));
//        assertEquals("C", arrayList.get(3));
//    }
//
//    @Test
//    public void testAddThrowExceptionWhenIndexLessThanZero() {
//        ArrayList arrayList = new ArrayList();
//        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> {
//            arrayList.add("A", -1); // потрібно погугліти як коректно перевірити саме цю помилку (ексепшен викидуєтсья й на іншу помилку)
//        });
//    }
//
//    @Test
//            public void testAddThrowExceptionWhenIndexLargerThanSize() {
//        ArrayList arrayList = new ArrayList(5);
//        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> {
//           ;arrayList.add("B", 3);
//        });
//        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> {
//            arrayList.add("C", 10);
//        });
//    }
//
//    @Test
//    public void testRemoveValueByIndexWorkCorrectly() {
//        ArrayList arrayList = new ArrayList (3);
//        arrayList.add("A");
//        arrayList.add("B");
//        arrayList.add("C");
//
//        assertEquals("B", arrayList.remove(1));
//        assertEquals(2, arrayList.size());
//        assertEquals("A", arrayList.get(0));
//        assertEquals("C", arrayList.get(1));
//    }
//
//    @Test
//    public void testRemoveThrowExceptionWhenIndexOutOfBounds() {
//        ArrayList arrayList = new ArrayList(5);
//        arrayList.add("A");
//        arrayList.add("B");
//        arrayList.add("C");
//
//        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> {
//           arrayList.remove(-1);
//        });
//        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> {
//            arrayList.remove(-3);
//        });
//        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> {
//            arrayList.remove(10);
//        });
//    }
//
//    @Test
//    public void testGetThrowExceptionWhenIndexOutOfBounds() {
//        ArrayList arrayList = new ArrayList(5);
//        arrayList.add("A");
//        arrayList.add("B");
//        arrayList.add("C");
//
//        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> {
//            arrayList.get(-1);
//        });
//        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> {
//            arrayList.get(4);
//        });
//        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> {
//            arrayList.get(10);
//        });
//    }
//
//    @Test
//    public void testSetWorkCorrectly() {
//        ArrayList arrayList = new ArrayList(3);
//        arrayList.add("A");
//        arrayList.add("B");
//        arrayList.add("C");
//
//        assertEquals(3, arrayList.size());
//        assertEquals("B", arrayList.get(1));
//
//        Object result = arrayList.set("D", 1);
//
//        assertEquals(3, arrayList.size());
//        assertEquals("D", arrayList.get(1));
//        assertEquals("B", result);
//    }
//
//    @Test
//    public void testSetThrowExceptionWhenIndexOutOfBounds() {
//        ArrayList arrayList = new ArrayList();
//        arrayList.add("A");
//        arrayList.add("B");
//        arrayList.add("C");
//
//        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> {
//            arrayList.set("D", -1);
//        });
//        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> {
//           arrayList.set("D", 5);
//        });
//    }
//
//    @Test
//    public void testClearRemoveAllElements() {
//        ArrayList arrayList = new ArrayList();
//        arrayList.add("A");
//        arrayList.add("B");
//
//        arrayList.clear();
//
//        assertEquals(0, arrayList.size());
//    }
//
//    @Test
//    public void testIsEmptyReturnsRightBoolean() {
//        ArrayList arrayList = new ArrayList();
//        arrayList.add("A");
//
//        assertFalse(arrayList.isEmpty());
//
//        arrayList.clear();
//
//        assertTrue(arrayList.isEmpty());
//    }
//
//    @Test
//    public void testContainsReturnsRightBoolean() {
//        ArrayList arrayList = new ArrayList();
//        arrayList.add("A");
//        arrayList.add("B");
//        arrayList.add("C");
//
//        assertTrue(arrayList.contains("B"));
//        assertFalse(arrayList.contains("D"));
//        assertFalse(arrayList.contains(null));
//    }
//
//    @Test
//    public void testIndexOfReturnsRightIndex() {
//        ArrayList arrayList = new ArrayList();
//        arrayList.add("A");
//        arrayList.add("B");
//        arrayList.add("B");
//
//        assertEquals(1, arrayList.indexOf("B"));
//        assertEquals(-1, arrayList.indexOf("C"));
//        assertEquals(-1, arrayList.indexOf(null));
//    }
//
//    @Test
//    public void testLastIndexOfReturnRightIndex() {
//        ArrayList arrayList = new ArrayList();
//        arrayList.add("A");
//        arrayList.add("B");
//        arrayList.add("B");
//
//        assertEquals(2, arrayList.lastIndexOf("B"));
//        assertEquals(-1, arrayList.lastIndexOf("C"));
//        assertEquals(-1, arrayList.lastIndexOf(null));
//    }
//
//    @Test
//    public void testToStringPrintsAllValues() {
//        ArrayList arrayList = new ArrayList();
//        arrayList.add("A");
//        arrayList.add("B");
//        arrayList.add("C");
//
//        assertEquals("[A, B, C]", arrayList.toString());
//    }
}
