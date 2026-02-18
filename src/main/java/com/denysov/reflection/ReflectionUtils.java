package com.denysov.reflection;

import com.denysov.datastructures.list.ArrayList;

import java.lang.classfile.Interfaces;
import java.lang.reflect.*;

import static java.lang.reflect.AccessibleObject.setAccessible;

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
            if (constructor.getParameterCount() == 0) {
                Object result = constructor.newInstance();
                return result;
            }
        }
        throw new IllegalArgumentException("Class doesn't have default constructor");
    }

//    Метод принимает object и вызывает у него все методы без параметров

    static void invokeMethodsWithoutParameters(Object object) throws InvocationTargetException, IllegalAccessException {
        Class clazz = object.getClass();

        Method[] methods = clazz.getDeclaredMethods(); // можно getMethods(), но есть нюансы (ниже)
        for (Method method : methods) {
            int modifiers = method.getModifiers();
            if (method.getParameterCount() == 0 && Modifier.isPublic(modifiers)) { // после того как в TestVo добавились защищенные методы, дополнительно проверяем метод на публичность, но можно использовать method.setAccessible(true)
//                String name = method.getName();
//                if (name.equals("wait") || name.equals("notify") || name.equals("notifyAll")) { // проверка, если используем getMethods() (тянем также все системные методы)
//                    continue;
//                }
                method.invoke(object);
            }
        }
    }

//    Метод принимает object и выводит на экран все сигнатуры методов в который есть final

    static boolean printFinalMethods(Object object) {
        Class clazz = object.getClass();
        boolean finalMethodWasPrinted = false;
        Method[] methods = clazz.getDeclaredMethods();
        for (Method method : methods) {
            int modifiers = method.getModifiers();
            if (Modifier.isFinal(modifiers)) {
                System.out.println("Found the Final method: " + method.getName());
                finalMethodWasPrinted = true;
            }
        }
        return finalMethodWasPrinted;
    }

//    Метод принимает Class и выводит все не публичные методы этого класса

    static boolean printNonpublicMethods(Class clazz) {
        boolean nonpublicMethodsWasPrinted = false;
        Method[] methods = clazz.getDeclaredMethods();
        for (Method method : methods) {
            int modifier = method.getModifiers();
            if (Modifier.isPublic(modifier)) continue;
            System.out.println("Found the nonpublic method: " + method.getName());
            nonpublicMethodsWasPrinted = true;
        }
        return nonpublicMethodsWasPrinted;
    }

//    Метод принимает Class и выводит всех предков класса и все интерфейсы которое класс имплементирует

    static boolean printParentsAndInterfaces(Class clazz) {
        boolean parentsAndInterfacesPrinted = false;
        Class parent = clazz.getSuperclass();
        while (parent != null) {
            System.out.println("Found the parent class: " + parent.getSimpleName());
            parentsAndInterfacesPrinted = true;
            parent = parent.getSuperclass();
        }
        Class[] interfaces = clazz.getInterfaces();
        for (Class anInterface : interfaces) {
            System.out.println("Found the interface: " + anInterface.getSimpleName());
            parentsAndInterfacesPrinted = true;
        }
        return parentsAndInterfacesPrinted;
    }

//    Метод принимает объект и меняет всего его приватные поля на их нулевые значение (null, 0, false etc)+

    static void changePrivateFieldsToNullValues(Object object) throws IllegalAccessException {
        Field[] fields = object.getClass().getDeclaredFields();
        for (Field field : fields) {
            int modifier = field.getModifiers();
            if (Modifier.isPrivate(modifier)) {
                field.setAccessible(true);
                Class type = field.getType();
                if (type.isPrimitive()) {
                    Object zeroValue = Array.get(Array.newInstance(type, 1), 0); // создается пустой массив нужного типа примитивов на 1 элемент, где по умолчанию значение null, false, 0, 0.0 и т.д., и этот элемент достается из него (а так бы пришлось перебирать все (почти все, некоторые можно сгруппировать) типы примитивов)
                    field.set(object, zeroValue);
                } else field.set(object, null);
            }
        }
    }

}
