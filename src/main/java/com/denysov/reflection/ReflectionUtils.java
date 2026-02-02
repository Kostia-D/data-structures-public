package com.denysov.reflection;

import com.denysov.datastructures.list.ArrayList;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

public class ReflectionUtils {

// Метод принимает класс и возвращает созданный объект этого класса

    static Object create(Class clazz) throws InvocationTargetException, InstantiationException, IllegalAccessException, NoSuchMethodException, NoSuchFieldException {

        Field field = clazz.getDeclaredField("isCreatedWithDefaultConstructor");
        System.out.println(field.getType());
        System.out.println(field.getType() == boolean.class);
        Field field2 = clazz.getDeclaredField("testList");
        System.out.println(field2.getType());
        System.out.println(field2.getType() == java.util.ArrayList.class); // Можно было б просто "... == ArrayList.class", но в пакете есть еще мой ArrayList

        // getType() позволяет узнать тип переменной через рефлексию


        // Constructor constructor = clazz.getConstructor();
        
        Constructor[] constructors = clazz.getConstructors(); // возвращает массив конструкторов

        for (Constructor constructor : constructors) {
            if(constructor.getParameterCount() == 0) {
                Object result = constructor.newInstance();
                return result;
            }
        }
        
        throw new IllegalArgumentException("Class doesn't have default constructor");
    }
}
