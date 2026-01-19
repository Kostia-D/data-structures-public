package com.denysov.datastructures;

import com.denysov.datastructures.list.ArrayList;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.sql.SQLOutput;

public class Test {
    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
//        Class clazz = Person.class;
//
//        Field[] fields = clazz.getDeclaredFields();
//        for (Field field : fields){
//            System.out.println(field.getGenericType());
//            System.out.println(field);
//        }

//        String[] array = {"A", "B", "C"};
//        print(array);
//        print(10, "A", "B", "C");

//        Method printNameMethod = clazz.getMethod("printName");
//        System.out.println(printNameMethod);
//
//        Person person = new Person();
//        person.name = "Tolik";
//        printNameMethod.invoke(person);

        ArrayList arraylist = new ArrayList();

        Class clazz = arraylist.getClass();
        for (Field declaredField : clazz.getDeclaredFields()) {
            System.out.println(declaredField);
            if (declaredField.getName().equals("size2")) {
                declaredField.setAccessible(true);
                declaredField.set(arraylist, -100_000); // должно поменять значение (после declaredField.setAccessible(true);), даже final
            }
        }

        System.out.println(arraylist.getSize2()); // на этапе компиляции Java для оптимизации ставит в геттер 10 (значение final из arraylist.size2)
        System.out.println(arraylist.size2); // на этапе компиляции Java для оптимизации ставит сюда 10 (значение final из arraylist.size2)

    }



//    static void print(String[] array) {
    static void print(int prefix, String... array) {
        //  array is String[]
        for (String s : array) {
            System.out.println(prefix + s);
        }
    }
}

class Person {
    String name;
    double salary;
    public int age;

    public void printName() {
        System.out.println("my name is : " + name);
    }

    public void printName(int count) {
        for (int i = 0; i < count; i++) {
            System.out.println("my name is : " + name);
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}