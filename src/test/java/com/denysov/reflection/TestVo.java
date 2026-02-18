package com.denysov.reflection;

import java.io.Serializable;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Arrays;

public class TestVo extends ParentTestVo implements parentInterface, Serializable, Cloneable {
    boolean isCreatedWithDefaultConstructor;
    boolean isCreatedWithIntConstructor;
    boolean isMethodCalled = false;
    private String stringValue = "String";
    private int[] intArrayValue = {1, 2, 3};
    private ArrayList arrayListValue = new ArrayList(Arrays.asList("One", "Two", "Three"));
    private int intValue = 10;
    private boolean booleanValue = true;
    private double doubleValue = 1.23;
    private float floatValue = 1.2f;
    private long longValue = 100L;
    private char charValue = 'A';
    private byte byteValue = 1;
    private short shortValue = 5;


    ArrayList testList;

    public TestVo() {
        isCreatedWithDefaultConstructor = true;
    }

    public TestVo(int value) {
        isCreatedWithIntConstructor = true;
    }

    public void doSomething() {
        System.out.println("Method do something");
        isMethodCalled = true;
    }

    public void normalMethod() {
        System.out.println("Normal method");
    }

    public final void finalMethod() {
        System.out.println("Final method");
    }

    private void privateMethod() {
        System.out.println("Private method");
    }

    protected void protectedMethod() {
        System.out.println("Protected method");
    }

    void defaultMethod() {
        System.out.println("Default method");
    }

    @Override
    public void print() {
        System.out.println("Interface method");
    }

    public int getIntValue() {
        return intValue;
    }

    public boolean isBooleanValue() {
        return booleanValue;
    }

    public String getStringValue() {
        return stringValue;
    }

    public int[] getIntArrayValue() {
        return intArrayValue;
    }

    public ArrayList getArrayListValue() {
        return arrayListValue;
    }

    public double getDoubleValue() {
        return doubleValue;
    }

    public float getFloatValue() {
        return floatValue;
    }

    public long getLongValue() {
        return longValue;
    }

    public char getCharValue() {
        return charValue;
    }

    public byte getByteValue() {
        return byteValue;
    }

    public short getShortValue() {
        return shortValue;
    }
}
