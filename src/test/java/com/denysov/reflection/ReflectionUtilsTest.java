package com.denysov.reflection;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

import static org.junit.jupiter.api.Assertions.*;

class ReflectionUtilsTest {

    @Test
    public void testCreateObjectBasedOnDefaultConstructor() throws InvocationTargetException, InstantiationException, IllegalAccessException, NoSuchMethodException, NoSuchFieldException {
        Object obj = ReflectionUtils.create(TestVo.class);

        assertNotNull(obj);
//        assertTrue(obj instanceof TestVo); // в данном случае лучше не использовать, потому что будет проходить на наследниках класса
//        assertTrue(obj instanceof Object);
        assertEquals(TestVo.class, obj.getClass());
        TestVo testVo = (TestVo) obj;
        assertTrue(testVo.isCreatedWithDefaultConstructor);
        assertFalse(testVo.isCreatedWithIntConstructor);
    }

    @Test
    public void testPrintText() throws InvocationTargetException, IllegalAccessException {
        TestVo testVo = new TestVo();

        assertFalse(testVo.isMethodCalled);
        ReflectionUtils.invokeMethodsWithoutParameters(testVo);
        assertTrue(testVo.isMethodCalled);
    }

    @Test
    public void testPrintFinalMethods() {
        TestVo testVo = new TestVo();

        boolean isFinalMethodWasPrinted = ReflectionUtils.printFinalMethods(testVo);
        assertTrue(isFinalMethodWasPrinted);
    }

    @Test
    public void testPrintNonpublicMethods() {
        boolean isNonpublicMethodsWasPrinted = ReflectionUtils.printNonpublicMethods(TestVo.class);
        assertTrue(isNonpublicMethodsWasPrinted);
    }

    @Test
    public void testPrintParentsAndInterfaces() {
        boolean isParentsAndInterfacesPrinted = ReflectionUtils.printParentsAndInterfaces(TestVo.class);
        assertTrue(isParentsAndInterfacesPrinted);
    }

    @Test
    public void testChangePrivateFieldsToNullValues() throws IllegalAccessException {
        TestVo testVo = new TestVo();

        assertEquals("String", testVo.getStringValue());
        assertNotNull(testVo.getIntArrayValue());
        assertNotNull(testVo.getArrayListValue());
        assertEquals(10, testVo.getIntValue());
        assertTrue(testVo.isBooleanValue());
        assertEquals(1.23d, testVo.getDoubleValue());
        assertEquals(1.2f, testVo.getFloatValue());
        assertEquals(100L, testVo.getLongValue());
        assertEquals('A', testVo.getCharValue());
        assertEquals(1, testVo.getByteValue());
        assertEquals(5, testVo.getShortValue());

        ReflectionUtils.changePrivateFieldsToNullValues(testVo);

        assertNull(testVo.getStringValue());
        assertNull(testVo.getIntArrayValue());
        assertNull(testVo.getArrayListValue());
        assertEquals(0, testVo.getIntValue());
        assertFalse(testVo.isBooleanValue());
        assertEquals(0.0d, testVo.getDoubleValue());
        assertEquals(0.0f, testVo.getFloatValue());
        assertEquals(0L, testVo.getLongValue());
        assertEquals('\u0000', testVo.getCharValue());
        assertEquals(0, testVo.getByteValue());
        assertEquals(0, testVo.getShortValue());
    }

}