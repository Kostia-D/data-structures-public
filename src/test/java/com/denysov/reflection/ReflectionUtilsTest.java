package com.denysov.reflection;

import org.junit.jupiter.api.Test;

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

}